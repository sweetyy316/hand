package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.User49791;

import java.util.List;

/**
 * 用户个人表(User49791)资源库
 *
 * @author
 * @since 2025-07-24 17:33:53
 */
public interface User49791Repository extends BaseRepository<User49791> {
    /**
     * 查询
     *
     * @param user49791 查询条件
     * @return 返回值
     */
    List<User49791> selectList(User49791 user49791);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    User49791 selectByPrimary(Long id);
}
