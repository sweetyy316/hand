package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.WeatherNight;

import java.util.List;

/**
 * 夜间天气信息表(WeatherNight)应用服务
 *
 * @author
 * @since 2025-08-07 17:52:11
 */
public interface WeatherNightService {

    /**
     * 查询数据
     *
     * @param pageRequest   分页参数
     * @param weatherNights 查询条件
     * @return 返回值
     */
    Page<WeatherNight> selectList(PageRequest pageRequest, WeatherNight weatherNights);

    /**
     * 保存数据
     *
     * @param weatherNights 数据
     */
    void saveData(List<WeatherNight> weatherNights);

}

