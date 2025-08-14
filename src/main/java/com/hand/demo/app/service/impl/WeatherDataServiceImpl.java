package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.WeatherDataService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.WeatherData;
import com.hand.demo.domain.repository.WeatherDataRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 天气数据主表(WeatherData)应用服务
 *
 * @author
 * @since 2025-08-07 17:51:43
 */
@Service
public class WeatherDataServiceImpl implements WeatherDataService {
    @Autowired
    private WeatherDataRepository weatherDataRepository;

    @Override
    public Page<WeatherData> selectList(PageRequest pageRequest, WeatherData weatherData) {
        return PageHelper.doPageAndSort(pageRequest, () -> weatherDataRepository.selectList(weatherData));
    }

    @Override
    public void saveData(List<WeatherData> weatherDatas) {
        List<WeatherData> insertList = weatherDatas.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<WeatherData> updateList = weatherDatas.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        weatherDataRepository.batchInsertSelective(insertList);
        weatherDataRepository.batchUpdateByPrimaryKeySelective(updateList);
    }
}

