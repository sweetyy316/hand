package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.CityInfo;

import java.util.List;

/**
 * 城市信息表(CityInfo)资源库
 *
 * @author
 * @since 2025-08-07 17:50:59
 */
public interface CityInfoRepository extends BaseRepository<CityInfo> {
    /**
     * 查询
     *
     * @param cityInfo 查询条件
     * @return 返回值
     */
    List<CityInfo> selectList(CityInfo cityInfo);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    CityInfo selectByPrimary(Long id);
}
