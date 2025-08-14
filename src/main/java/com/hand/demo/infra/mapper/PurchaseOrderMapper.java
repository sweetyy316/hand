package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.PurchaseOrder;

import java.util.List;

/**
 * 采购订单表(PurchaseOrder)应用服务
 *
 * @author
 * @since 2025-08-12 16:34:44
 */
public interface PurchaseOrderMapper extends BaseMapper<PurchaseOrder> {
    /**
     * 基础查询
     * @param purchaseOrder 查询条件
     * @return 返回值
     */
    List<PurchaseOrder> selectList(PurchaseOrder purchaseOrder);
}

