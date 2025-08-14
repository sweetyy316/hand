package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.CityInfo;
import com.hand.demo.domain.repository.CityInfoRepository;
import com.hand.demo.infra.mapper.CityInfoMapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 城市信息表(CityInfo)资源库
 *
 * @author
 * @since 2025-08-07 17:50:59
 */
@Component
public class CityInfoRepositoryImpl extends BaseRepositoryImpl<CityInfo> implements CityInfoRepository {
    @Resource
    private CityInfoMapper cityInfoMapper;

    @Override
    public List<CityInfo> selectList(CityInfo cityInfo) {
        return cityInfoMapper.selectList(cityInfo);
    }

    @Override
    public CityInfo selectByPrimary(Long id) {
        CityInfo cityInfo = new CityInfo();
        cityInfo.setId(id);
        List<CityInfo> cityInfos = cityInfoMapper.selectList(cityInfo);
        if (cityInfos.size() == 0) {
            return null;
        }
        return cityInfos.get(0);
    }

}

