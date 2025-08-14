package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.InterfaceContextService;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.InterfaceContext;
import com.hand.demo.domain.repository.InterfaceContextRepository;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 接口上下文信息表(InterfaceContext)应用服务
 *
 * @author
 * @since 2025-08-07 17:53:07
 */
@Service
public class InterfaceContextServiceImpl implements InterfaceContextService {
    @Autowired
    private InterfaceContextRepository interfaceContextRepository;

    @Override
    public Page<InterfaceContext> selectList(PageRequest pageRequest, InterfaceContext interfaceContext) {
        return PageHelper.doPageAndSort(pageRequest, () -> interfaceContextRepository.selectList(interfaceContext));
    }

    @Override
    public void saveData(List<InterfaceContext> interfaceContexts) {
        List<InterfaceContext> insertList = interfaceContexts.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<InterfaceContext> updateList = interfaceContexts.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        interfaceContextRepository.batchInsertSelective(insertList);
        interfaceContextRepository.batchUpdateByPrimaryKeySelective(updateList);
    }
}

