package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.WeatherNight;
import com.hand.demo.domain.repository.WeatherNightRepository;
import com.hand.demo.infra.mapper.WeatherNightMapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 夜间天气信息表(WeatherNight)资源库
 *
 * @author
 * @since 2025-08-07 17:52:11
 */
@Component
public class WeatherNightRepositoryImpl extends BaseRepositoryImpl<WeatherNight> implements WeatherNightRepository {
    @Resource
    private WeatherNightMapper weatherNightMapper;

    @Override
    public List<WeatherNight> selectList(WeatherNight weatherNight) {
        return weatherNightMapper.selectList(weatherNight);
    }

    @Override
    public WeatherNight selectByPrimary(Long id) {
        WeatherNight weatherNight = new WeatherNight();
        weatherNight.setId(id);
        List<WeatherNight> weatherNights = weatherNightMapper.selectList(weatherNight);
        if (weatherNights.size() == 0) {
            return null;
        }
        return weatherNights.get(0);
    }

}

