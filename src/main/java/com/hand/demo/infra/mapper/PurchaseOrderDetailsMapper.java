package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.PurchaseOrderDetails;

import java.util.List;

/**
 * 采购订单详情表（根据实际业务场景命名）(PurchaseOrderDetails)应用服务
 *
 * @author
 * @since 2025-08-13 17:41:47
 */
public interface PurchaseOrderDetailsMapper extends BaseMapper<PurchaseOrderDetails> {
    /**
     * 基础查询
     *
     * @param purchaseOrderDetails 查询条件
     * @return 返回值
     */
    List<PurchaseOrderDetails> selectList(PurchaseOrderDetails purchaseOrderDetails);
}

