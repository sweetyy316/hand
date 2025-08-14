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
import com.hand.demo.app.service.WeatherDataService;
import com.hand.demo.domain.entity.WeatherData;
import com.hand.demo.domain.repository.WeatherDataRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 天气数据主表(WeatherData)表控制层
 *
 * @author
 * @since 2025-08-07 17:51:43
 */

@RestController("weatherDataController.v1")
@RequestMapping("/v1/{organizationId}/weather-datas")
public class WeatherDataController extends BaseController {

    @Autowired
    private WeatherDataRepository weatherDataRepository;

    @Autowired
    private WeatherDataService weatherDataService;

    @ApiOperation(value = "天气数据主表列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<WeatherData>> list(WeatherData weatherData, @PathVariable Long organizationId,
                                                  @ApiIgnore @SortDefault(value = WeatherData.FIELD_ID,
                                                          direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<WeatherData> list = weatherDataService.selectList(pageRequest, weatherData);
        return Results.success(list);
    }

    @ApiOperation(value = "天气数据主表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<WeatherData> detail(@PathVariable Long id) {
        WeatherData weatherData = weatherDataRepository.selectByPrimary(id);
        return Results.success(weatherData);
    }

    @ApiOperation(value = "创建或更新天气数据主表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<WeatherData>> save(@PathVariable Long organizationId, @RequestBody List<WeatherData> weatherDatas) {
        validObject(weatherDatas);
        SecurityTokenHelper.validTokenIgnoreInsert(weatherDatas);
        weatherDatas.forEach(item -> item.setTenantId(organizationId));
        weatherDataService.saveData(weatherDatas);
        return Results.success(weatherDatas);
    }

    @ApiOperation(value = "删除天气数据主表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<WeatherData> weatherDatas) {
        SecurityTokenHelper.validToken(weatherDatas);
        weatherDataRepository.batchDeleteByPrimaryKey(weatherDatas);
        return Results.success();
    }

}

