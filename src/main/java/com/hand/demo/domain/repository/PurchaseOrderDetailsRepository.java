package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.PurchaseOrderDetails;

import java.util.List;

/**
 * 采购订单详情表（根据实际业务场景命名）(PurchaseOrderDetails)资源库
 *
 * @author
 * @since 2025-08-13 17:41:47
 */
public interface PurchaseOrderDetailsRepository extends BaseRepository<PurchaseOrderDetails> {
    /**
     * 查询
     *
     * @param purchaseOrderDetails 查询条件
     * @return 返回值
     */
    List<PurchaseOrderDetails> selectList(PurchaseOrderDetails purchaseOrderDetails);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    PurchaseOrderDetails selectByPrimary(Long id);
}
