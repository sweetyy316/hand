package com.hand.demo.infra.repository.impl;

import org.apache.commons.collections.CollectionUtils;
import org.hzero.mybatis.base.impl.BaseRepositoryImpl;
import org.springframework.stereotype.Component;
import com.hand.demo.domain.entity.Image49791;
import com.hand.demo.domain.repository.Image49791Repository;
import com.hand.demo.infra.mapper.Image49791Mapper;

import javax.annotation.Resource;
import java.util.List;

/**
 * 图片表(Image49791)资源库
 *
 * @author
 * @since 2025-07-24 15:34:24
 */
@Component
public class Image49791RepositoryImpl extends BaseRepositoryImpl<Image49791> implements Image49791Repository {
    @Resource
    private Image49791Mapper image49791Mapper;

    @Override
    public List<Image49791> selectList(Image49791 image49791) {
        return image49791Mapper.selectList(image49791);
    }

    @Override
    public Image49791 selectByPrimary(Long id) {
        Image49791 image49791 = new Image49791();
        image49791.setId(id);
        List<Image49791> image49791s = image49791Mapper.selectList(image49791);
        if (image49791s.size() == 0) {
            return null;
        }
        return image49791s.get(0);
    }

}

