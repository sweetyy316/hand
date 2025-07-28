package com.hand.demo.app.service.impl;

import com.hand.demo.api.dto.UserHomePageInfoDTO;
import com.hand.demo.app.service.ImageService;
import com.hand.demo.app.service.UserService;
import com.hand.demo.domain.entity.Image;
import com.hand.demo.domain.entity.User;
import com.hand.demo.domain.repository.UserRepository;
import com.hand.demo.infra.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ImageService imageService;

    private UserRepository userRepository;

    @Autowired
    private void setTrainTestRepository(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    @Override
    public void createUser(User user) {
        user.setCreationDate(LocalDateTime.now());
        user.setLastUpdateDate(LocalDateTime.now());
        userMapper.insert(user);
    }

    @Override
    public void updateUser(User user) {
        user.setLastUpdateDate(LocalDateTime.now());
        userMapper.update(user);
    }

    @Override
    public void deleteUser(Long id) {
        userMapper.deleteById(id);
    }

    @Override
    public User getUserById(Long id) {
        return userMapper.selectById(id);
    }

    @Override
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    @Override
    public UserHomePageInfoDTO getUserHomePageInfo(Long userId) {
        User user = userRepository.getUserById(userId);
        List<Image> recentImages = imageService.getRecentImagesByUserId(userId, 10);
        return new UserHomePageInfoDTO(user, recentImages);
    }
}

