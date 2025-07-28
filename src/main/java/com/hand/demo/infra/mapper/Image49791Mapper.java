package com.hand.demo.infra.mapper;

import io.choerodon.mybatis.common.BaseMapper;
import com.hand.demo.domain.entity.Image49791;

import java.util.List;

/**
 * 图片表(Image49791)应用服务
 *
 * @author
 * @since 2025-07-24 15:34:24
 */
public interface Image49791Mapper extends BaseMapper<Image49791> {
    /**
     * 基础查询
     *
     * @param image49791 查询条件
     * @return 返回值
     */
    List<Image49791> selectList(Image49791 image49791);
}

