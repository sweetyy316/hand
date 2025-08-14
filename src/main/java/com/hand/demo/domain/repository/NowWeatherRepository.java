package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.NowWeather;

import java.util.List;

/**
 * 当前天气信息表(NowWeather)资源库
 *
 * @author
 * @since 2025-08-07 19:05:51
 */
public interface NowWeatherRepository extends BaseRepository<NowWeather> {
    /**
     * 查询
     *
     * @param nowWeather 查询条件
     * @return 返回值
     */
    List<NowWeather> selectList(NowWeather nowWeather);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    NowWeather selectByPrimary(Long id);
}
