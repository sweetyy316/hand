package com.hand.demo.infra.repository.impl;

import com.hand.demo.domain.entity.User;
import com.hand.demo.domain.repository.UserRepository;
import com.hand.demo.infra.mapper.UserMapper;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {

    @Resource
    private UserMapper userMapper;
    @Override
    public void createUser(User user) {
        userMapper.insert(user);
    }

    @Override
    public void updateUser(User user){
        userMapper.update(user);
    }

    @Override
    public void deleteUser(Long id){
        userMapper.deleteById(id);
    }

    @Override
    public User getUserById(Long id){
        return userMapper.selectById(id);
    }

    @Override
    public List<User> getAllUsers(){
        return userMapper.selectAll();
    }
}
