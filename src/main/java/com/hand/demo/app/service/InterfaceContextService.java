package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.InterfaceContext;

import java.util.List;

/**
 * 接口上下文信息表(InterfaceContext)应用服务
 *
 * @author
 * @since 2025-08-07 17:53:07
 */
public interface InterfaceContextService {

    /**
     * 查询数据
     *
     * @param pageRequest       分页参数
     * @param interfaceContexts 查询条件
     * @return 返回值
     */
    Page<InterfaceContext> selectList(PageRequest pageRequest, InterfaceContext interfaceContexts);

    /**
     * 保存数据
     *
     * @param interfaceContexts 数据
     */
    void saveData(List<InterfaceContext> interfaceContexts);

}

