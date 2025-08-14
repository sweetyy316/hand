package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.NowWeather;

import java.util.List;

/**
 * 当前天气信息表(NowWeather)应用服务
 *
 * @author
 * @since 2025-08-07 19:05:51
 */
public interface NowWeatherMapper extends BaseMapper<NowWeather> {
    /**
     * 基础查询
     *
     * @param nowWeather 查询条件
     * @return 返回值
     */
    List<NowWeather> selectList(NowWeather nowWeather);
}

