package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.WeatherData;
import com.hand.demo.domain.repository.WeatherDataRepository;
import com.hand.demo.infra.mapper.WeatherDataMapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 天气数据主表(WeatherData)资源库
 *
 * @author
 * @since 2025-08-07 17:51:42
 */
@Component
public class WeatherDataRepositoryImpl extends BaseRepositoryImpl<WeatherData> implements WeatherDataRepository {
    @Resource
    private WeatherDataMapper weatherDataMapper;

    @Override
    public List<WeatherData> selectList(WeatherData weatherData) {
        return weatherDataMapper.selectList(weatherData);
    }

    @Override
    public WeatherData selectByPrimary(Long id) {
        WeatherData weatherData = new WeatherData();
        weatherData.setId(id);
        List<WeatherData> weatherDatas = weatherDataMapper.selectList(weatherData);
        if (weatherDatas.size() == 0) {
            return null;
        }
        return weatherDatas.get(0);
    }

}

