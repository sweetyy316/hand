package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.WeatherDay;

import java.util.List;

/**
 * 白天天气信息表(WeatherDay)应用服务
 *
 * @author
 * @since 2025-08-07 17:51:55
 */
public interface WeatherDayMapper extends BaseMapper<WeatherDay> {
    /**
     * 基础查询
     *
     * @param weatherDay 查询条件
     * @return 返回值
     */
    List<WeatherDay> selectList(WeatherDay weatherDay);
}

