package com.hand.demo.app.service.impl;

import com.hand.demo.domain.entity.PurchaseOrder;
import io.choerodon.core.domain.Page;
import io.choerodon.core.oauth.DetailsHelper;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.hzero.boot.workflow.WorkflowClient;
import org.hzero.boot.workflow.dto.RunInstance;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.PurchaseOrderService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.PurchaseOrder;
import com.hand.demo.domain.repository.PurchaseOrderRepository;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 采购订单表(PurchaseOrder)应用服务
 *
 * @author
 * @since 2025-08-12 16:34:44
 */
@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {
    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private WorkflowClient workflowClient;

    @Override
    public Page<PurchaseOrder> selectList(PageRequest pageRequest, PurchaseOrder purchaseOrder) {
        return PageHelper.doPageAndSort(pageRequest, () -> purchaseOrderRepository.selectList(purchaseOrder));
    }

    @Override
    public void saveData(List<PurchaseOrder> purchaseOrders) {
        List<PurchaseOrder> insertList = purchaseOrders.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<PurchaseOrder> updateList = purchaseOrders.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        purchaseOrderRepository.batchInsertSelective(insertList);
        purchaseOrderRepository.batchUpdateByPrimaryKeySelective(updateList);
    }

    @Override
    public void updatePassStatus(Long instanceid) {
        updateOrderStatus(instanceid, "审批通过");
    }

    @Override
    public void updateWaitStatus(Long instanceid) {
        updateOrderStatus(instanceid, "审批中");
    }

    @Override
    public void updateFailStatus(Long instanceid) {
        updateOrderStatus(instanceid, "审批拒绝");
    }

    @Override
    public RunInstance workflow(Long id) {
        HashMap<String, Object> variableMap = new HashMap<>();
        variableMap.put("employeeId", 49791L);
        variableMap.put("id", id);
        String bussinessKey = UUID.randomUUID().toString();
        RunInstance w = workflowClient.startInstanceByFlowKey(DetailsHelper.getUserDetails().getTenantId(),  "49791tj", bussinessKey, "EMPLOYEE", "49791", variableMap);

        //依据id查询采购订单
        PurchaseOrder purchaseOrder = purchaseOrderRepository.selectByPrimary(id);
        purchaseOrder.setInstanceId(w.getInstanceId());
        purchaseOrderRepository.updateByPrimaryKey(purchaseOrder);

        return w;
    }

    /**
     * 更新采购订单状态的通用方法
     *
     * @param instanceId 实例ID
     * @param status 要更新的状态
     */
    private void updateOrderStatus(Long instanceId, String status) {
        PurchaseOrder image = new PurchaseOrder();
        image.setInstanceId(instanceId);
        List<PurchaseOrder> image1 = purchaseOrderRepository.selectList(image);

        if (!image1.isEmpty()) {
            PurchaseOrder imageAns = image1.get(0);
            imageAns.setOrderstatus(status);
            purchaseOrderRepository.updateByPrimaryKey(imageAns);
        }
    }

}

