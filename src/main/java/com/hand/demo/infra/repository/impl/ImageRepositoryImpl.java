package com.hand.demo.infra.repository.impl;

import com.hand.demo.domain.entity.Image;
import com.hand.demo.domain.repository.ImageRepository;
import com.hand.demo.infra.mapper.ImageMapper;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class ImageRepositoryImpl implements ImageRepository {

    @Resource
    private ImageMapper imageMapper;

    @Override
    public List<Image> selectByUserId(Long userId) {
        return imageMapper.selectByUserId(userId);
    }

    @Override
    public List<Image> selectByName(String name) {
        return imageMapper.selectByName(name);
    }

    @Override
    public Image selectById(Long id) {
        return imageMapper.selectById(id);
    }
}
