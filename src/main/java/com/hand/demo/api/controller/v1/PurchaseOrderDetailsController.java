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
import com.hand.demo.app.service.PurchaseOrderDetailsService;
import com.hand.demo.domain.entity.PurchaseOrderDetails;
import com.hand.demo.domain.repository.PurchaseOrderDetailsRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 采购订单详情表（根据实际业务场景命名）(PurchaseOrderDetails)表控制层
 *
 * @author
 * @since 2025-08-13 17:41:47
 */

@RestController("purchaseOrderDetailsController.v1")
@RequestMapping("/v1/{organizationId}/purchase-order-detailss")
public class PurchaseOrderDetailsController extends BaseController {

    @Autowired
    private PurchaseOrderDetailsRepository purchaseOrderDetailsRepository;

    @Autowired
    private PurchaseOrderDetailsService purchaseOrderDetailsService;

    @ApiOperation(value = "采购订单详情表（根据实际业务场景命名）列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<PurchaseOrderDetails>> list(PurchaseOrderDetails purchaseOrderDetails, @PathVariable Long organizationId,
                                                           @ApiIgnore @SortDefault(value = PurchaseOrderDetails.FIELD_ID,
                                                                   direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<PurchaseOrderDetails> list = purchaseOrderDetailsService.selectList(pageRequest, purchaseOrderDetails);
        return Results.success(list);
    }

    @ApiOperation(value = "采购订单详情表（根据实际业务场景命名）明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<PurchaseOrderDetails> detail(@PathVariable Long id) {
        PurchaseOrderDetails purchaseOrderDetails = purchaseOrderDetailsRepository.selectByPrimary(id);
        return Results.success(purchaseOrderDetails);
    }

    @ApiOperation(value = "创建或更新采购订单详情表（根据实际业务场景命名）")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<PurchaseOrderDetails>> save(@PathVariable Long organizationId, @RequestBody List<PurchaseOrderDetails> purchaseOrderDetailss) {
        validObject(purchaseOrderDetailss);
        SecurityTokenHelper.validTokenIgnoreInsert(purchaseOrderDetailss);
        purchaseOrderDetailss.forEach(item -> item.setTenantId(organizationId));
        purchaseOrderDetailsService.saveData(purchaseOrderDetailss);
        return Results.success(purchaseOrderDetailss);
    }

    @ApiOperation(value = "删除采购订单详情表（根据实际业务场景命名）")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<PurchaseOrderDetails> purchaseOrderDetailss) {
        SecurityTokenHelper.validToken(purchaseOrderDetailss);
        purchaseOrderDetailsRepository.batchDeleteByPrimaryKey(purchaseOrderDetailss);
        return Results.success();
    }

}

