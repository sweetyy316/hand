package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.PurchaseOrderItems;
import com.hand.demo.domain.repository.PurchaseOrderItemsRepository;
import com.hand.demo.infra.mapper.PurchaseOrderItemsMapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 采购订单子表（或对应业务表，根据实际场景命名）(PurchaseOrderItems)资源库
 *
 * @author
 * @since 2025-08-12 18:20:46
 */
@Component
public class PurchaseOrderItemsRepositoryImpl extends BaseRepositoryImpl<PurchaseOrderItems> implements PurchaseOrderItemsRepository {
    @Resource
    private PurchaseOrderItemsMapper purchaseOrderItemsMapper;

    @Override
    public List<PurchaseOrderItems> selectList(PurchaseOrderItems purchaseOrderItems) {
        return purchaseOrderItemsMapper.selectList(purchaseOrderItems);
    }

    @Override
    public PurchaseOrderItems selectByPrimary(Long id) {
        PurchaseOrderItems purchaseOrderItems = new PurchaseOrderItems();
        purchaseOrderItems.setId(id);
        List<PurchaseOrderItems> purchaseOrderItemss = purchaseOrderItemsMapper.selectList(purchaseOrderItems);
        if (purchaseOrderItemss.size() == 0) {
            return null;
        }
        return purchaseOrderItemss.get(0);
    }

}

