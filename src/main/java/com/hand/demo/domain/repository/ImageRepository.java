package com.hand.demo.domain.repository;

import com.hand.demo.domain.entity.Image;

import java.util.List;

public interface ImageRepository {
    List<Image> selectByUserId(Long userId);
    List<Image> selectByName(String name);
    Image selectById(Long id);
}
