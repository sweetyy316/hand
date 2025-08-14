package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.CityInfo;

import java.util.List;

/**
 * 城市信息表(CityInfo)应用服务
 *
 * @author
 * @since 2025-08-07 17:51:00
 */
public interface CityInfoService {

    /**
     * 查询数据
     *
     * @param pageRequest 分页参数
     * @param cityInfos   查询条件
     * @return 返回值
     */
    Page<CityInfo> selectList(PageRequest pageRequest, CityInfo cityInfos);

    /**
     * 保存数据
     *
     * @param cityInfos 数据
     */
    void saveData(List<CityInfo> cityInfos);

}

