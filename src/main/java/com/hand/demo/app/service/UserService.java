package com.hand.demo.app.service;

import com.hand.demo.api.dto.UserHomePageInfoDTO;
import com.hand.demo.domain.entity.User;

import java.util.List;

public interface UserService {

    public void createUser(User user);

    public void updateUser(User user);

    public void deleteUser(Long id);

    public User getUserById(Long id);

    public List<User> getAllUsers();

    UserHomePageInfoDTO getUserHomePageInfo(Long userId);

}
