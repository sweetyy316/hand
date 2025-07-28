package com.hand.demo.app.service.impl;

import com.hand.demo.app.service.ImageService;
import com.hand.demo.domain.entity.Image;
import com.hand.demo.infra.mapper.ImageMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ImageServiceImpl implements ImageService {

    @Autowired
    private ImageMapper imageMapper;

    @Override
    public List<Image> getImagesByUserId(Long userId) {
        return imageMapper.selectByUserId(userId);
    }

    @Override
    public List<Image> searchImagesByName(String name) {
        return imageMapper.selectByName(name);
    }

    @Override
    public Image getImageById(Long id) {
        return imageMapper.selectById(id);
    }

    /**
     * 查询用户最近上传的 limit 张图片
     *
     * @param userId 用户ID
     * @param limit  查询数量
     * @return 图片列表
     */
    @Override
    public List<Image> getRecentImagesByUserId(Long userId, int limit) {
        return imageMapper.selectRecentImagesByUserId(userId, limit);
    }
}
