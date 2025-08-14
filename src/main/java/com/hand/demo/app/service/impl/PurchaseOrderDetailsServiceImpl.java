package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.PurchaseOrderDetailsService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.PurchaseOrderDetails;
import com.hand.demo.domain.repository.PurchaseOrderDetailsRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 采购订单详情表（根据实际业务场景命名）(PurchaseOrderDetails)应用服务
 *
 * @author
 * @since 2025-08-13 17:41:47
 */
@Service
public class PurchaseOrderDetailsServiceImpl implements PurchaseOrderDetailsService {
    @Autowired
    private PurchaseOrderDetailsRepository purchaseOrderDetailsRepository;

    @Override
    public Page<PurchaseOrderDetails> selectList(PageRequest pageRequest, PurchaseOrderDetails purchaseOrderDetails) {
        return PageHelper.doPageAndSort(pageRequest, () -> purchaseOrderDetailsRepository.selectList(purchaseOrderDetails));
    }

    @Override
    public void saveData(List<PurchaseOrderDetails> purchaseOrderDetailss) {
        List<PurchaseOrderDetails> insertList = purchaseOrderDetailss.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<PurchaseOrderDetails> updateList = purchaseOrderDetailss.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        purchaseOrderDetailsRepository.batchInsertSelective(insertList);
        purchaseOrderDetailsRepository.batchUpdateByPrimaryKeySelective(updateList);
    }
}

