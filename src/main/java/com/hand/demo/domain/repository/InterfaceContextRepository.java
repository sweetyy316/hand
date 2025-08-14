package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.InterfaceContext;

import java.util.List;

/**
 * 接口上下文信息表(InterfaceContext)资源库
 *
 * @author
 * @since 2025-08-07 17:53:07
 */
public interface InterfaceContextRepository extends BaseRepository<InterfaceContext> {
    /**
     * 查询
     *
     * @param interfaceContext 查询条件
     * @return 返回值
     */
    List<InterfaceContext> selectList(InterfaceContext interfaceContext);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    InterfaceContext selectByPrimary(Long id);
}
