package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.User49791;

import java.util.List;

/**
 * 用户个人表(User49791)应用服务
 *
 * @author
 * @since 2025-07-24 17:33:53
 */
public interface User49791Mapper extends BaseMapper<User49791> {
    /**
     * 基础查询
     *
     * @param user49791 查询条件
     * @return 返回值
     */
    List<User49791> selectList(User49791 user49791);
}

