package com.hand.demo.domain.repository;

import com.hand.demo.domain.entity.User;

import java.util.List;

public interface UserRepository {
    public void createUser(User user);

    public void updateUser(User user);

    public void deleteUser(Long id);

    public User getUserById(Long id);

    public List<User> getAllUsers();
}
