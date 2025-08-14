package com.hand.demo.api.controller.v1;

import io.choerodon.core.domain.Page;
import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.mybatis.pagehelper.annotation.SortDefault;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import io.choerodon.mybatis.pagehelper.domain.Sort;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.ApiOperation;
import org.hzero.core.base.BaseController;
import org.hzero.core.util.Results;
import org.hzero.mybatis.helper.SecurityTokenHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hand.demo.app.service.PurchaseOrderItemsService;
import com.hand.demo.domain.entity.PurchaseOrderItems;
import com.hand.demo.domain.repository.PurchaseOrderItemsRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 采购订单子表（或对应业务表，根据实际场景命名）(PurchaseOrderItems)表控制层
 *
 * @author
 * @since 2025-08-12 18:20:46
 */

@RestController("purchaseOrderItemsController.v1")
@RequestMapping("/v1/{organizationId}/purchase-order-itemss")
public class PurchaseOrderItemsController extends BaseController {

    @Autowired
    private PurchaseOrderItemsRepository purchaseOrderItemsRepository;

    @Autowired
    private PurchaseOrderItemsService purchaseOrderItemsService;

    @ApiOperation(value = "采购订单子表（或对应业务表，根据实际场景命名）列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<PurchaseOrderItems>> list(PurchaseOrderItems purchaseOrderItems, @PathVariable Long organizationId,
                                                         @ApiIgnore @SortDefault(value = PurchaseOrderItems.FIELD_ID,
                                                                 direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<PurchaseOrderItems> list = purchaseOrderItemsService.selectList(pageRequest, purchaseOrderItems);
        return Results.success(list);
    }

    @ApiOperation(value = "采购订单子表（或对应业务表，根据实际场景命名）明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<PurchaseOrderItems> detail(@PathVariable Long id) {
        PurchaseOrderItems purchaseOrderItems = purchaseOrderItemsRepository.selectByPrimary(id);
        return Results.success(purchaseOrderItems);
    }

    @ApiOperation(value = "创建或更新采购订单子表（或对应业务表，根据实际场景命名）")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<PurchaseOrderItems>> save(@PathVariable Long organizationId, @RequestBody List<PurchaseOrderItems> purchaseOrderItemss) {
        validObject(purchaseOrderItemss);
       // SecurityTokenHelper.validTokenIgnoreInsert(purchaseOrderItemss);
        purchaseOrderItemss.forEach(item -> item.setTenantId(organizationId));
        purchaseOrderItemsService.saveData(purchaseOrderItemss);
        return Results.success(purchaseOrderItemss);
    }

    @ApiOperation(value = "删除采购订单子表（或对应业务表，根据实际场景命名）")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<PurchaseOrderItems> purchaseOrderItemss) {
      //  SecurityTokenHelper.validToken(purchaseOrderItemss);
        purchaseOrderItemsRepository.batchDeleteByPrimaryKey(purchaseOrderItemss);
        return Results.success();
    }

}

