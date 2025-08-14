package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.PurchaseOrderDetails;
import com.hand.demo.domain.repository.PurchaseOrderDetailsRepository;
import com.hand.demo.infra.mapper.PurchaseOrderDetailsMapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 采购订单详情表（根据实际业务场景命名）(PurchaseOrderDetails)资源库
 *
 * @author
 * @since 2025-08-13 17:41:47
 */
@Component
public class PurchaseOrderDetailsRepositoryImpl extends BaseRepositoryImpl<PurchaseOrderDetails> implements PurchaseOrderDetailsRepository {
    @Resource
    private PurchaseOrderDetailsMapper purchaseOrderDetailsMapper;

    @Override
    public List<PurchaseOrderDetails> selectList(PurchaseOrderDetails purchaseOrderDetails) {
        return purchaseOrderDetailsMapper.selectList(purchaseOrderDetails);
    }

    @Override
    public PurchaseOrderDetails selectByPrimary(Long id) {
        PurchaseOrderDetails purchaseOrderDetails = new PurchaseOrderDetails();
        purchaseOrderDetails.setId(id);
        List<PurchaseOrderDetails> purchaseOrderDetailss = purchaseOrderDetailsMapper.selectList(purchaseOrderDetails);
        if (purchaseOrderDetailss.size() == 0) {
            return null;
        }
        return purchaseOrderDetailss.get(0);
    }

}

