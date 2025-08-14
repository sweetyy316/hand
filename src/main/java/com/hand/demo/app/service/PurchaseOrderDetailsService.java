package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.PurchaseOrderDetails;

import java.util.List;

/**
 * 采购订单详情表（根据实际业务场景命名）(PurchaseOrderDetails)应用服务
 *
 * @author
 * @since 2025-08-13 17:41:47
 */
public interface PurchaseOrderDetailsService {

    /**
     * 查询数据
     *
     * @param pageRequest           分页参数
     * @param purchaseOrderDetailss 查询条件
     * @return 返回值
     */
    Page<PurchaseOrderDetails> selectList(PageRequest pageRequest, PurchaseOrderDetails purchaseOrderDetailss);

    /**
     * 保存数据
     *
     * @param purchaseOrderDetailss 数据
     */
    void saveData(List<PurchaseOrderDetails> purchaseOrderDetailss);

}

