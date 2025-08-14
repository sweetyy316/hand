package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.WeatherNight;

import java.util.List;

/**
 * 夜间天气信息表(WeatherNight)应用服务
 *
 * @author
 * @since 2025-08-07 17:52:11
 */
public interface WeatherNightMapper extends BaseMapper<WeatherNight> {
    /**
     * 基础查询
     *
     * @param weatherNight 查询条件
     * @return 返回值
     */
    List<WeatherNight> selectList(WeatherNight weatherNight);
}

