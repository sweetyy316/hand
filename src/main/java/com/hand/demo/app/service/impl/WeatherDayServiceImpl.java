package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.WeatherDayService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.WeatherDay;
import com.hand.demo.domain.repository.WeatherDayRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 白天天气信息表(WeatherDay)应用服务
 *
 * @author
 * @since 2025-08-07 17:51:56
 */
@Service
public class WeatherDayServiceImpl implements WeatherDayService {
    @Autowired
    private WeatherDayRepository weatherDayRepository;

    @Override
    public Page<WeatherDay> selectList(PageRequest pageRequest, WeatherDay weatherDay) {
        return PageHelper.doPageAndSort(pageRequest, () -> weatherDayRepository.selectList(weatherDay));
    }

    @Override
    public void saveData(List<WeatherDay> weatherDays) {
        List<WeatherDay> insertList = weatherDays.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<WeatherDay> updateList = weatherDays.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        weatherDayRepository.batchInsertSelective(insertList);
        weatherDayRepository.batchUpdateByPrimaryKeySelective(updateList);
    }
}

