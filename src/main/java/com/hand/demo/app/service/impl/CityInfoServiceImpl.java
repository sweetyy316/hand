package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.CityInfoService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.CityInfo;
import com.hand.demo.domain.repository.CityInfoRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 城市信息表(CityInfo)应用服务
 *
 * @author
 * @since 2025-08-07 17:51:00
 */
@Service
public class CityInfoServiceImpl implements CityInfoService {
    @Autowired
    private CityInfoRepository cityInfoRepository;

    @Override
    public Page<CityInfo> selectList(PageRequest pageRequest, CityInfo cityInfo) {
        return PageHelper.doPageAndSort(pageRequest, () -> cityInfoRepository.selectList(cityInfo));
    }

    @Override
    public void saveData(List<CityInfo> cityInfos) {
        List<CityInfo> insertList = cityInfos.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<CityInfo> updateList = cityInfos.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        cityInfoRepository.batchInsertSelective(insertList);
        cityInfoRepository.batchUpdateByPrimaryKeySelective(updateList);
    }
}

