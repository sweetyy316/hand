package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.InterfaceContext;

import java.util.List;

/**
 * 接口上下文信息表(InterfaceContext)应用服务
 *
 * @author
 * @since 2025-08-07 17:53:07
 */
public interface InterfaceContextMapper extends BaseMapper<InterfaceContext> {
    /**
     * 基础查询
     *
     * @param interfaceContext 查询条件
     * @return 返回值
     */
    List<InterfaceContext> selectList(InterfaceContext interfaceContext);
}

