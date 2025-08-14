package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.WeatherData;

import java.util.List;

/**
 * 天气数据主表(WeatherData)应用服务
 *
 * @author
 * @since 2025-08-07 17:51:42
 */
public interface WeatherDataMapper extends BaseMapper<WeatherData> {
    /**
     * 基础查询
     *
     * @param weatherData 查询条件
     * @return 返回值
     */
    List<WeatherData> selectList(WeatherData weatherData);
}

