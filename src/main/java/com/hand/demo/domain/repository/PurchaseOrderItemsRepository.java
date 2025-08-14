package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.PurchaseOrderItems;

import java.util.List;

/**
 * 采购订单子表（或对应业务表，根据实际场景命名）(PurchaseOrderItems)资源库
 *
 * @author
 * @since 2025-08-12 18:20:46
 */
public interface PurchaseOrderItemsRepository extends BaseRepository<PurchaseOrderItems> {
    /**
     * 查询
     * @param purchaseOrderItems 查询条件
     * @return 返回值
     */
    List<PurchaseOrderItems> selectList(PurchaseOrderItems purchaseOrderItems);

    /**
     * 根据主键查询（可关联表）
     * @param id 主键
     * @return 返回值
     */
    PurchaseOrderItems selectByPrimary(Long id);
}
