package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.PurchaseOrderItems;

import java.util.List;

/**
 * 采购订单子表（或对应业务表，根据实际场景命名）(PurchaseOrderItems)应用服务
 *
 * @author
 * @since 2025-08-12 18:20:46
 */
public interface PurchaseOrderItemsService {

    /**
     * 查询数据
     *
     * @param pageRequest 分页参数
     * @param purchaseOrderItemss 查询条件
     * @return 返回值
     */
    Page<PurchaseOrderItems> selectList(PageRequest pageRequest, PurchaseOrderItems purchaseOrderItemss);

    /**
     * 保存数据
     * @param purchaseOrderItemss 数据
     */
    void saveData(List<PurchaseOrderItems> purchaseOrderItemss);

}

