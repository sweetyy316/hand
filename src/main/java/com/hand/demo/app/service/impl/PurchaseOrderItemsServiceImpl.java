package com.hand.demo.app.service.impl;

import com.hand.demo.infra.constant.Tax;
import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.PurchaseOrderItemsService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.PurchaseOrderItems;
import com.hand.demo.domain.repository.PurchaseOrderItemsRepository;
import com.hand.demo.domain.repository.PurchaseOrderDetailsRepository;
import com.hand.demo.domain.repository.PurchaseOrderRepository;
import com.hand.demo.domain.entity.PurchaseOrderDetails;
import com.hand.demo.domain.entity.PurchaseOrder;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;

import static com.hand.demo.infra.constant.Tax.TAX_RATE_MAP;

/**
 * 采购订单子表（或对应业务表，根据实际场景命名）(PurchaseOrderItems)应用服务
 *
 * @author
 * @since 2025-08-12 18:20:46
 */
@Service
public class PurchaseOrderItemsServiceImpl implements PurchaseOrderItemsService {
    @Autowired
    private PurchaseOrderItemsRepository purchaseOrderItemsRepository;

    @Autowired
    private PurchaseOrderDetailsRepository purchaseOrderDetailsRepository;

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Override
    public Page<PurchaseOrderItems> selectList(PageRequest pageRequest, PurchaseOrderItems purchaseOrderItems) {
        return PageHelper.doPageAndSort(pageRequest, () -> purchaseOrderItemsRepository.selectList(purchaseOrderItems));
    }

    @Override
    public void saveData(List<PurchaseOrderItems> purchaseOrderItemss) {
        List<PurchaseOrderItems> insertList = purchaseOrderItemss.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<PurchaseOrderItems> updateList = purchaseOrderItemss.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        purchaseOrderItemsRepository.batchInsertSelective(insertList);
        purchaseOrderItemsRepository.batchUpdateByPrimaryKeySelective(updateList);
        // 计算含税总金额、未税总金额和税额并回填至PurchaseOrder表
       // calculateAndFillAmounts(purchaseOrderItemss);
    }


    /**
     * 计算含税总金额、未税总金额和税额并回填至PurchaseOrder表
     * @param purchaseOrderItemsList 采购订单子表列表
     */
    private void calculateAndFillAmounts(List<PurchaseOrderItems> purchaseOrderItemsList) {
        // 按detailId分组计算总金额
        Map<Long, List<PurchaseOrderItems>> itemsGroupedByDetailId = purchaseOrderItemsList.stream()
                .filter(item -> item.getDetailId() != null)
                .collect(Collectors.groupingBy(PurchaseOrderItems::getDetailId));

        // 遍历每个分组计算金额
        itemsGroupedByDetailId.forEach((detailId, items) -> {
            // 获取对应的PurchaseOrderDetails
            PurchaseOrderDetails details = purchaseOrderDetailsRepository.selectByPrimary(detailId);
            if (details != null) {
                // 计算未税总金额
                double untaxedTotal = items.stream()
                        .mapToDouble(item -> {
                            int quantity = item.getQuantity() != null ? item.getQuantity() : 0;
                            double priceExcludeTax = details.getPriceexcludetax() != null ? details.getPriceexcludetax() : 0;
                            return quantity * priceExcludeTax;
                        })
                        .sum();

                // 根据税码获取税率
                double taxRate = 0.0;
                if (!items.isEmpty()) {
                    String taxCode = items.get(0).getTax();
                    if (taxCode != null && !taxCode.isEmpty()) {
                        taxRate =  Tax.TAX_RATE_MAP.getOrDefault(taxCode, 0.0);

                    }
                }

                // 使用税码计算含税总金额
                double taxTotal = untaxedTotal * (1 + taxRate);

                // 计算税额
                double taxAmount = taxTotal - untaxedTotal;

                // 计算含税单价
                double priceIncludeTax = 0;
                if (!items.isEmpty()) {
                    int quantity = items.stream().mapToInt(PurchaseOrderItems::getQuantity).sum();
                    if (quantity > 0) {
                        priceIncludeTax = (int) Math.round(taxTotal / quantity);
                    }
                }

                // 回填含税单价到PurchaseOrderDetails
                details.setPriceincludetax(priceIncludeTax);
                purchaseOrderDetailsRepository.updateByPrimaryKey(details);

                // 更新PurchaseOrder
                PurchaseOrder purchaseOrder = purchaseOrderRepository.selectByPrimary(details.getOrderId());
                if (purchaseOrder != null) {
                    purchaseOrder.setUntaxedtotalamount(untaxedTotal);
                    purchaseOrder.setTaxtotalamount(taxTotal);
                    purchaseOrder.setTaxamount(taxAmount);
                    purchaseOrderRepository.updateByPrimaryKey(purchaseOrder);
                }
            }
        });
    }
}