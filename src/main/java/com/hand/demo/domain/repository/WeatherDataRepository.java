package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.WeatherData;

import java.util.List;

/**
 * 天气数据主表(WeatherData)资源库
 *
 * @author
 * @since 2025-08-07 17:51:42
 */
public interface WeatherDataRepository extends BaseRepository<WeatherData> {
    /**
     * 查询
     *
     * @param weatherData 查询条件
     * @return 返回值
     */
    List<WeatherData> selectList(WeatherData weatherData);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    WeatherData selectByPrimary(Long id);
}
