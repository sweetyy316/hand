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
import com.hand.demo.app.service.NowWeatherService;
import com.hand.demo.domain.entity.NowWeather;
import com.hand.demo.domain.repository.NowWeatherRepository;
import springfox.documentation.annotations.ApiIgnore;

import java.util.List;

/**
 * 当前天气信息表(NowWeather)表控制层
 *
 * @author
 * @since 2025-08-07 19:05:51
 */

@RestController("nowWeatherController.v1")
@RequestMapping("/v1/{organizationId}/now-weathers")
public class NowWeatherController extends BaseController {

    @Autowired
    private NowWeatherRepository nowWeatherRepository;

    @Autowired
    private NowWeatherService nowWeatherService;

    @ApiOperation(value = "当前天气信息表列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<NowWeather>> list(NowWeather nowWeather, @PathVariable Long organizationId,
                                                 @ApiIgnore @SortDefault(value = NowWeather.FIELD_ID,
                                                         direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<NowWeather> list = nowWeatherService.selectList(pageRequest, nowWeather);
        return Results.success(list);
    }

    @ApiOperation(value = "当前天气信息表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<NowWeather> detail(@PathVariable Long id) {
        NowWeather nowWeather = nowWeatherRepository.selectByPrimary(id);
        return Results.success(nowWeather);
    }

    @ApiOperation(value = "创建或更新当前天气信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<NowWeather>> save(@PathVariable Long organizationId, @RequestBody List<NowWeather> nowWeathers) {
        validObject(nowWeathers);
        SecurityTokenHelper.validTokenIgnoreInsert(nowWeathers);
        nowWeathers.forEach(item -> item.setTenantId(organizationId));
        nowWeatherService.saveData(nowWeathers);
        return Results.success(nowWeathers);
    }

    @ApiOperation(value = "删除当前天气信息表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<NowWeather> nowWeathers) {
        SecurityTokenHelper.validToken(nowWeathers);
        nowWeatherRepository.batchDeleteByPrimaryKey(nowWeathers);
        return Results.success();
    }

}

