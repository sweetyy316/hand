package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.NowWeatherService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.NowWeather;
import com.hand.demo.domain.repository.NowWeatherRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 当前天气信息表(NowWeather)应用服务
 *
 * @author
 * @since 2025-08-07 19:05:51
 */
@Service
public class NowWeatherServiceImpl implements NowWeatherService {
    @Autowired
    private NowWeatherRepository nowWeatherRepository;

    @Override
    public Page<NowWeather> selectList(PageRequest pageRequest, NowWeather nowWeather) {
        return PageHelper.doPageAndSort(pageRequest, () -> nowWeatherRepository.selectList(nowWeather));
    }

    @Override
    public void saveData(List<NowWeather> nowWeathers) {
        List<NowWeather> insertList = nowWeathers.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<NowWeather> updateList = nowWeathers.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        nowWeatherRepository.batchInsertSelective(insertList);
        nowWeatherRepository.batchUpdateByPrimaryKeySelective(updateList);
    }
}

