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
import com.hand.demo.app.service.WeatherNightService;
import com.hand.demo.domain.entity.WeatherNight;
import com.hand.demo.domain.repository.WeatherNightRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 夜间天气信息表(WeatherNight)表控制层
 *
 * @author
 * @since 2025-08-07 17:52:11
 */

@RestController("weatherNightController.v1")
@RequestMapping("/v1/{organizationId}/weather-nights")
public class WeatherNightController extends BaseController {

    @Autowired
    private WeatherNightRepository weatherNightRepository;

    @Autowired
    private WeatherNightService weatherNightService;

    @ApiOperation(value = "夜间天气信息表列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<WeatherNight>> list(WeatherNight weatherNight, @PathVariable Long organizationId,
                                                   @ApiIgnore @SortDefault(value = WeatherNight.FIELD_ID,
                                                           direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<WeatherNight> list = weatherNightService.selectList(pageRequest, weatherNight);
        return Results.success(list);
    }

    @ApiOperation(value = "夜间天气信息表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<WeatherNight> detail(@PathVariable Long id) {
        WeatherNight weatherNight = weatherNightRepository.selectByPrimary(id);
        return Results.success(weatherNight);
    }

    @ApiOperation(value = "创建或更新夜间天气信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<WeatherNight>> save(@PathVariable Long organizationId, @RequestBody List<WeatherNight> weatherNights) {
        validObject(weatherNights);
        SecurityTokenHelper.validTokenIgnoreInsert(weatherNights);
        weatherNights.forEach(item -> item.setTenantId(organizationId));
        weatherNightService.saveData(weatherNights);
        return Results.success(weatherNights);
    }

    @ApiOperation(value = "删除夜间天气信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<WeatherNight> weatherNights) {
        SecurityTokenHelper.validToken(weatherNights);
        weatherNightRepository.batchDeleteByPrimaryKey(weatherNights);
        return Results.success();
    }

}

