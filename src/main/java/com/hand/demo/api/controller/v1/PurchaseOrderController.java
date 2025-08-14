package com.hand.demo.api.controller.v1;

import io.choerodon.core.domain.Page;
import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.mybatis.pagehelper.annotation.SortDefault;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import io.choerodon.mybatis.pagehelper.domain.Sort;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.ApiOperation;
import org.hzero.boot.workflow.dto.RunInstance;
import org.hzero.core.base.BaseController;
import org.hzero.core.util.Results;
import org.hzero.mybatis.helper.SecurityTokenHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hand.demo.app.service.PurchaseOrderService;
import com.hand.demo.domain.entity.PurchaseOrder;
import com.hand.demo.domain.repository.PurchaseOrderRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.HashMap;
import java.util.List;

/**
 * 采购订单表(PurchaseOrder)表控制层
 *
 * @author
 * @since 2025-08-12 16:34:44
 */

@RestController("purchaseOrderController.v1")
@RequestMapping("/v1/{organizationId}/purchase-orders")
public class PurchaseOrderController extends BaseController {

    @Autowired
    private PurchaseOrderRepository purchaseOrderRepository;

    @Autowired
    private PurchaseOrderService purchaseOrderService;

    @ApiOperation(value = "采购订单表列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<PurchaseOrder>> list(PurchaseOrder purchaseOrder, @PathVariable Long organizationId,
                                                    @ApiIgnore @SortDefault(value = PurchaseOrder.FIELD_ID,
                                                            direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<PurchaseOrder> list = purchaseOrderService.selectList(pageRequest, purchaseOrder);
        return Results.success(list);
    }

    @ApiOperation(value = "采购订单表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<PurchaseOrder> detail(@PathVariable Long id) {
        PurchaseOrder purchaseOrder = purchaseOrderRepository.selectByPrimary(id);
        return Results.success(purchaseOrder);
    }

    @ApiOperation(value = "创建或更新采购订单表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<PurchaseOrder>> save(@PathVariable Long organizationId, @RequestBody List<PurchaseOrder> purchaseOrders) {
        validObject(purchaseOrders);
      //  SecurityTokenHelper.validTokenIgnoreInsert(purchaseOrders);
        purchaseOrders.forEach(item -> item.setTenantId(organizationId));
        purchaseOrderService.saveData(purchaseOrders);
        return Results.success(purchaseOrders);
    }

    @ApiOperation(value = "删除采购订单表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<PurchaseOrder> purchaseOrders) {
      //  SecurityTokenHelper.validToken(purchaseOrders);
        purchaseOrderRepository.batchDeleteByPrimaryKey(purchaseOrders);
        return Results.success();
    }


    @ApiOperation(value = "更新订单状态通过")
    @Permission(level = ResourceLevel.ORGANIZATION,permissionPublic = true)
    @PostMapping("/updatePassStatus")
    public ResponseEntity<?> updatePassStatus(@RequestParam("instanceid") Long instanceid
    ) {
        purchaseOrderService.updatePassStatus(instanceid);
        return Results.success();
    }

    @ApiOperation(value = "更新订单状态为审批中")
    @Permission(level = ResourceLevel.ORGANIZATION,permissionPublic = true)
    @PostMapping("/waitStatus")
    public ResponseEntity<?> updateWaitStatus(@RequestParam("instanceid") Long instanceid
    ) {
        purchaseOrderService.updateWaitStatus(instanceid);
        return Results.success();
    }

    @ApiOperation(value = "更新订单状态失败")
    @Permission(level = ResourceLevel.ORGANIZATION,permissionPublic = true)
    @PostMapping("/updateFailStatus")
    public ResponseEntity<?> updateFailStatus(@RequestParam("instanceid") Long instanceid
    ) {
        purchaseOrderService.updateFailStatus(instanceid);
        return Results.success();
    }

    @ApiOperation(value = "订单审批工作流启动")
    @Permission(level = ResourceLevel.ORGANIZATION,permissionPublic = true)
    @PostMapping("/orderworkflow")
    public ResponseEntity<RunInstance> startInstanceByDeploymentId(
            @RequestParam("id") Long id
    ) {
        //return Results.success(workflowClient.startInstanceByFlowKeyWithMultipartFile(tenantId, flowKey, businessKey, dimension, starter, variableMap, fileList));
//        variableMap.put("DEMO_326", "1");
//        variableMap.put("applyDescription", "请假");


        return Results.success(purchaseOrderService.workflow(id));
    }
}

