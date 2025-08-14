package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.CityInfo;

import java.util.List;

/**
 * 城市信息表(CityInfo)应用服务
 *
 * @author
 * @since 2025-08-07 17:50:59
 */
public interface CityInfoMapper extends BaseMapper<CityInfo> {
    /**
     * 基础查询
     *
     * @param cityInfo 查询条件
     * @return 返回值
     */
    List<CityInfo> selectList(CityInfo cityInfo);
}

