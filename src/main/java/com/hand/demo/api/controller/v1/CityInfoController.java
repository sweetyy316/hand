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
import com.hand.demo.app.service.CityInfoService;
import com.hand.demo.domain.entity.CityInfo;
import com.hand.demo.domain.repository.CityInfoRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 城市信息表(CityInfo)表控制层
 *
 * @author
 * @since 2025-08-07 17:51:00
 */

@RestController("cityInfoController.v1")
@RequestMapping("/v1/{organizationId}/city-infos")
public class CityInfoController extends BaseController {

    @Autowired
    private CityInfoRepository cityInfoRepository;

    @Autowired
    private CityInfoService cityInfoService;

    @ApiOperation(value = "城市信息表列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<CityInfo>> list(CityInfo cityInfo, @PathVariable Long organizationId,
                                               @ApiIgnore @SortDefault(value = CityInfo.FIELD_ID,
                                                       direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<CityInfo> list = cityInfoService.selectList(pageRequest, cityInfo);
        return Results.success(list);
    }

    @ApiOperation(value = "城市信息表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<CityInfo> detail(@PathVariable Long id) {
        CityInfo cityInfo = cityInfoRepository.selectByPrimary(id);
        return Results.success(cityInfo);
    }

    @ApiOperation(value = "创建或更新城市信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<CityInfo>> save(@PathVariable Long organizationId, @RequestBody List<CityInfo> cityInfos) {
        validObject(cityInfos);
        SecurityTokenHelper.validTokenIgnoreInsert(cityInfos);
        cityInfos.forEach(item -> item.setTenantId(organizationId));
        cityInfoService.saveData(cityInfos);
        return Results.success(cityInfos);
    }

    @ApiOperation(value = "删除城市信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<CityInfo> cityInfos) {
        SecurityTokenHelper.validToken(cityInfos);
        cityInfoRepository.batchDeleteByPrimaryKey(cityInfos);
        return Results.success();
    }

}

