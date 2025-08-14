package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.PurchaseOrderItems;

import java.util.List;

/**
 * 采购订单子表（或对应业务表，根据实际场景命名）(PurchaseOrderItems)应用服务
 *
 * @author
 * @since 2025-08-12 18:20:46
 */
public interface PurchaseOrderItemsMapper extends BaseMapper<PurchaseOrderItems> {
    /**
     * 基础查询
     * @param purchaseOrderItems 查询条件
     * @return 返回值
     */
    List<PurchaseOrderItems> selectList(PurchaseOrderItems purchaseOrderItems);
}

