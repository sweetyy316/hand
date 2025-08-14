package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.WeatherDay;

import java.util.List;

/**
 * 白天天气信息表(WeatherDay)资源库
 *
 * @author
 * @since 2025-08-07 17:51:55
 */
public interface WeatherDayRepository extends BaseRepository<WeatherDay> {
    /**
     * 查询
     *
     * @param weatherDay 查询条件
     * @return 返回值
     */
    List<WeatherDay> selectList(WeatherDay weatherDay);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    WeatherDay selectByPrimary(Long id);
}
