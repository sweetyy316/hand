package com.hand.demo.app.service;

import com.hand.demo.domain.entity.Image;

import java.util.List;

public interface ImageService {
    List<Image> getImagesByUserId(Long userId);
    List<Image> searchImagesByName(String name);
    Image getImageById(Long id);
    List<Image> getRecentImagesByUserId(Long userId, int limit);

}

