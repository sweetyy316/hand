package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.User49791;
import com.hand.demo.domain.repository.User49791Repository;
import com.hand.demo.infra.mapper.User49791Mapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 用户个人表(User49791)资源库
 *
 * @author
 * @since 2025-07-24 17:33:53
 */
@Component
public class User49791RepositoryImpl extends BaseRepositoryImpl<User49791> implements User49791Repository {
    @Resource
    private User49791Mapper user49791Mapper;

    @Override
    public List<User49791> selectList(User49791 user49791) {
        return user49791Mapper.selectList(user49791);
    }

    @Override
    public User49791 selectByPrimary(Long id) {
        User49791 user49791 = new User49791();
        user49791.setId(id);
        List<User49791> user49791s = user49791Mapper.selectList(user49791);
        if (user49791s.size() == 0) {
            return new User49791();
        }
        return user49791s.get(0);
    }

}

