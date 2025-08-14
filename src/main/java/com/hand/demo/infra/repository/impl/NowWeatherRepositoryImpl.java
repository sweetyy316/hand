package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.NowWeather;
import com.hand.demo.domain.repository.NowWeatherRepository;
import com.hand.demo.infra.mapper.NowWeatherMapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 当前天气信息表(NowWeather)资源库
 *
 * @author
 * @since 2025-08-07 19:05:51
 */
@Component
public class NowWeatherRepositoryImpl extends BaseRepositoryImpl<NowWeather> implements NowWeatherRepository {
    @Resource
    private NowWeatherMapper nowWeatherMapper;

    @Override
    public List<NowWeather> selectList(NowWeather nowWeather) {
        return nowWeatherMapper.selectList(nowWeather);
    }

    @Override
    public NowWeather selectByPrimary(Long id) {
        NowWeather nowWeather = new NowWeather();
        nowWeather.setId(id);
        List<NowWeather> nowWeathers = nowWeatherMapper.selectList(nowWeather);
        if (nowWeathers.size() == 0) {
            return null;
        }
        return nowWeathers.get(0);
    }

}

