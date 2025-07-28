package com.hand.demo.domain.repository;

import org.hzero.mybatis.base.BaseRepository;
import com.hand.demo.domain.entity.Image49791;

import java.util.List;

/**
 * 图片表(Image49791)资源库
 *
 * @author
 * @since 2025-07-24 15:34:24
 */
public interface Image49791Repository extends BaseRepository<Image49791> {
    /**
     * 查询
     *
     * @param image49791 查询条件
     * @return 返回值
     */
    List<Image49791> selectList(Image49791 image49791);

    /**
     * 根据主键查询（可关联表）
     *
     * @param id 主键
     * @return 返回值
     */
    Image49791 selectByPrimary(Long id);
}
