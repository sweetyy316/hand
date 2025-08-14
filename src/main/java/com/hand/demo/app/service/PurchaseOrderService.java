package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.PurchaseOrder;
import org.hzero.boot.workflow.dto.RunInstance;

import java.util.List;

/**
 * 采购订单表(PurchaseOrder)应用服务
 *
 * @author
 * @since 2025-08-12 16:34:44
 */
public interface PurchaseOrderService {

    /**
     * 查询数据
     *
     * @param pageRequest 分页参数
     * @param purchaseOrders 查询条件
     * @return 返回值
     */
    Page<PurchaseOrder> selectList(PageRequest pageRequest, PurchaseOrder purchaseOrders);

    /**
     * 保存数据
     * @param purchaseOrders 数据
     */
    void saveData(List<PurchaseOrder> purchaseOrders);

    void updatePassStatus(Long instanceid);

    void updateWaitStatus(Long instanceid);

    void updateFailStatus(Long instanceid);

    RunInstance workflow(Long id);
}

