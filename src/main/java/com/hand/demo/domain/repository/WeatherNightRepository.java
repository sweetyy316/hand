package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.WeatherNight;

import java.util.List;

/**
 * 夜间天气信息表(WeatherNight)资源库
 *
 * @author
 * @since 2025-08-07 17:52:11
 */
public interface WeatherNightRepository extends BaseRepository<WeatherNight> {
    /**
     * 查询
     *
     * @param weatherNight 查询条件
     * @return 返回值
     */
    List<WeatherNight> selectList(WeatherNight weatherNight);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    WeatherNight selectByPrimary(Long id);
}
