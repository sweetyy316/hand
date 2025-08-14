package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.InterfaceContext;
import com.hand.demo.domain.repository.InterfaceContextRepository;
import com.hand.demo.infra.mapper.InterfaceContextMapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 接口上下文信息表(InterfaceContext)资源库
 *
 * @author
 * @since 2025-08-07 17:53:07
 */
@Component
public class InterfaceContextRepositoryImpl extends BaseRepositoryImpl<InterfaceContext> implements InterfaceContextRepository {
    @Resource
    private InterfaceContextMapper interfaceContextMapper;

    @Override
    public List<InterfaceContext> selectList(InterfaceContext interfaceContext) {
        return interfaceContextMapper.selectList(interfaceContext);
    }

    @Override
    public InterfaceContext selectByPrimary(Long id) {
        InterfaceContext interfaceContext = new InterfaceContext();
        interfaceContext.setId(id);
        List<InterfaceContext> interfaceContexts = interfaceContextMapper.selectList(interfaceContext);
        if (interfaceContexts.size() == 0) {
            return null;
        }
        return interfaceContexts.get(0);
    }

}

