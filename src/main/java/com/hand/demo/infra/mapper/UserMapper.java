package com.hand.demo.infra.mapper;

import com.hand.demo.domain.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {

    void insert(User user);

    void update(User user);
    void deleteById(Long id);
    User selectById(Long id);
    List<User> selectAll();
}
