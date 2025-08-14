package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.NowWeather;

import java.util.List;

/**
 * 当前天气信息表(NowWeather)应用服务
 *
 * @author
 * @since 2025-08-07 19:05:51
 */
public interface NowWeatherService {

    /**
     * 查询数据
     *
     * @param pageRequest 分页参数
     * @param nowWeathers 查询条件
     * @return 返回值
     */
    Page<NowWeather> selectList(PageRequest pageRequest, NowWeather nowWeathers);

    /**
     * 保存数据
     *
     * @param nowWeathers 数据
     */
    void saveData(List<NowWeather> nowWeathers);

}

