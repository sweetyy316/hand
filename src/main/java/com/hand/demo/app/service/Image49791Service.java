package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.Image49791;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.List;

/**
 * 图片表(Image49791)应用服务
 *
 * @author
 * @since 2025-07-24 15:34:24
 */
public interface Image49791Service {

    /**
     * 查询数据
     *
     * @param pageRequest 分页参数
     * @param image49791s 查询条件
     * @return 返回值
     */
    Page<Image49791> selectList(PageRequest pageRequest, Image49791 image49791s);

    /**
     * 保存数据
     *
     * @param image49791s 数据
     */
    void saveData(List<Image49791> image49791s);

    /**
     * 根据用户ID查询图片列表
     *
     * @param userId 用户ID
     * @return 图片列表
     */
    List<Image49791> queryByUserId(Long userId);

    void view(Long id);

    void download(Long id);

}

