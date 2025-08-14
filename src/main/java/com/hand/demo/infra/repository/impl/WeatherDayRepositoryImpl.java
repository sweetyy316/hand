package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.WeatherDay;
import com.hand.demo.domain.repository.WeatherDayRepository;
import com.hand.demo.infra.mapper.WeatherDayMapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 白天天气信息表(WeatherDay)资源库
 *
 * @author
 * @since 2025-08-07 17:51:55
 */
@Component
public class WeatherDayRepositoryImpl extends BaseRepositoryImpl<WeatherDay> implements WeatherDayRepository {
    @Resource
    private WeatherDayMapper weatherDayMapper;

    @Override
    public List<WeatherDay> selectList(WeatherDay weatherDay) {
        return weatherDayMapper.selectList(weatherDay);
    }

    @Override
    public WeatherDay selectByPrimary(Long id) {
        WeatherDay weatherDay = new WeatherDay();
        weatherDay.setId(id);
        List<WeatherDay> weatherDays = weatherDayMapper.selectList(weatherDay);
        if (weatherDays.size() == 0) {
            return null;
        }
        return weatherDays.get(0);
    }

}

