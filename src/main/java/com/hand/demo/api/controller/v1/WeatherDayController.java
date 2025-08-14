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
import com.hand.demo.app.service.WeatherDayService;
import com.hand.demo.domain.entity.WeatherDay;
import com.hand.demo.domain.repository.WeatherDayRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 白天天气信息表(WeatherDay)表控制层
 *
 * @author
 * @since 2025-08-07 17:51:56
 */

@RestController("weatherDayController.v1")
@RequestMapping("/v1/{organizationId}/weather-days")
public class WeatherDayController extends BaseController {

    @Autowired
    private WeatherDayRepository weatherDayRepository;

    @Autowired
    private WeatherDayService weatherDayService;

    @ApiOperation(value = "白天天气信息表列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<WeatherDay>> list(WeatherDay weatherDay, @PathVariable Long organizationId,
                                                 @ApiIgnore @SortDefault(value = WeatherDay.FIELD_ID,
                                                         direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<WeatherDay> list = weatherDayService.selectList(pageRequest, weatherDay);
        return Results.success(list);
    }

    @ApiOperation(value = "白天天气信息表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<WeatherDay> detail(@PathVariable Long id) {
        WeatherDay weatherDay = weatherDayRepository.selectByPrimary(id);
        return Results.success(weatherDay);
    }

    @ApiOperation(value = "创建或更新白天天气信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<WeatherDay>> save(@PathVariable Long organizationId, @RequestBody List<WeatherDay> weatherDays) {
        validObject(weatherDays);
        SecurityTokenHelper.validTokenIgnoreInsert(weatherDays);
        weatherDays.forEach(item -> item.setTenantId(organizationId));
        weatherDayService.saveData(weatherDays);
        return Results.success(weatherDays);
    }

    @ApiOperation(value = "删除白天天气信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<WeatherDay> weatherDays) {
        SecurityTokenHelper.validToken(weatherDays);
        weatherDayRepository.batchDeleteByPrimaryKey(weatherDays);
        return Results.success();
    }

}

