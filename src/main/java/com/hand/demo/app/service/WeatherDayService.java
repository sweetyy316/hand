package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.WeatherDay;

import java.util.List;

/**
 * 白天天气信息表(WeatherDay)应用服务
 *
 * @author
 * @since 2025-08-07 17:51:55
 */
public interface WeatherDayService {

    /**
     * 查询数据
     *
     * @param pageRequest 分页参数
     * @param weatherDays 查询条件
     * @return 返回值
     */
    Page<WeatherDay> selectList(PageRequest pageRequest, WeatherDay weatherDays);

    /**
     * 保存数据
     *
     * @param weatherDays 数据
     */
    void saveData(List<WeatherDay> weatherDays);

}

