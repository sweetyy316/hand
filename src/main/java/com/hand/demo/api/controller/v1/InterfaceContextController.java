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
import com.hand.demo.app.service.InterfaceContextService;
import com.hand.demo.domain.entity.InterfaceContext;
import com.hand.demo.domain.repository.InterfaceContextRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 接口上下文信息表(InterfaceContext)表控制层
 *
 * @author
 * @since 2025-08-07 17:53:07
 */

@RestController("interfaceContextController.v1")
@RequestMapping("/v1/{organizationId}/interface-contexts")
public class InterfaceContextController extends BaseController {

    @Autowired
    private InterfaceContextRepository interfaceContextRepository;

    @Autowired
    private InterfaceContextService interfaceContextService;

    @ApiOperation(value = "接口上下文信息表列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<InterfaceContext>> list(InterfaceContext interfaceContext, @PathVariable Long organizationId,
                                                       @ApiIgnore @SortDefault(value = InterfaceContext.FIELD_ID,
                                                               direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<InterfaceContext> list = interfaceContextService.selectList(pageRequest, interfaceContext);
        return Results.success(list);
    }

    @ApiOperation(value = "接口上下文信息表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<InterfaceContext> detail(@PathVariable Long id) {
        InterfaceContext interfaceContext = interfaceContextRepository.selectByPrimary(id);
        return Results.success(interfaceContext);
    }

    @ApiOperation(value = "创建或更新接口上下文信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<InterfaceContext>> save(@PathVariable Long organizationId, @RequestBody List<InterfaceContext> interfaceContexts) {
        validObject(interfaceContexts);
        SecurityTokenHelper.validTokenIgnoreInsert(interfaceContexts);
        interfaceContexts.forEach(item -> item.setTenantId(organizationId));
        interfaceContextService.saveData(interfaceContexts);
        return Results.success(interfaceContexts);
    }

    @ApiOperation(value = "删除接口上下文信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<InterfaceContext> interfaceContexts) {
        SecurityTokenHelper.validToken(interfaceContexts);
        interfaceContextRepository.batchDeleteByPrimaryKey(interfaceContexts);
        return Results.success();
    }

}

