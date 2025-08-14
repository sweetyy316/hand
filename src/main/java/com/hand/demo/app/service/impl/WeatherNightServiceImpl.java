package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.WeatherNightService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.WeatherNight;
import com.hand.demo.domain.repository.WeatherNightRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 夜间天气信息表(WeatherNight)应用服务
 *
 * @author
 * @since 2025-08-07 17:52:11
 */
@Service
public class WeatherNightServiceImpl implements WeatherNightService {
    @Autowired
    private WeatherNightRepository weatherNightRepository;

    @Override
    public Page<WeatherNight> selectList(PageRequest pageRequest, WeatherNight weatherNight) {
        return PageHelper.doPageAndSort(pageRequest, () -> weatherNightRepository.selectList(weatherNight));
    }

    @Override
    public void saveData(List<WeatherNight> weatherNights) {
        List<WeatherNight> insertList = weatherNights.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<WeatherNight> updateList = weatherNights.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        weatherNightRepository.batchInsertSelective(insertList);
        weatherNightRepository.batchUpdateByPrimaryKeySelective(updateList);
    }
}

