package com.hand.demo.infra.mapper;

import com.hand.demo.domain.entity.Image;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ImageMapper {
    List<Image> selectByUserId(Long userId);

    List<Image> selectByName(String name);

    Image selectById(Long id);

    List<Image> selectRecentImagesByUserId(@Param("userId") Long userId, @Param("limit") int limit);

}
