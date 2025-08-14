package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.WeatherData;

import java.util.List;

/**
 * 天气数据主表(WeatherData)应用服务
 *
 * @author
 * @since 2025-08-07 17:51:42
 */
public interface WeatherDataService {

    /**
     * 查询数据
     *
     * @param pageRequest  分页参数
     * @param weatherDatas 查询条件
     * @return 返回值
     */
    Page<WeatherData> selectList(PageRequest pageRequest, WeatherData weatherDatas);

    /**
     * 保存数据
     *
     * @param weatherDatas 数据
     */
    void saveData(List<WeatherData> weatherDatas);

}

