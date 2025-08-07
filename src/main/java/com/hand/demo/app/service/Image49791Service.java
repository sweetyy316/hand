package com.hand.demo.app.service;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import com.hand.demo.domain.entity.Image49791;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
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

    /**
     * 上传图片文件
     *
     * @param organizationId 组织ID
     * @param file 文件
     * @param userId 用户ID
     * @param imageName 图片名称
     * @param info 图片信息
     * @return 上传的图片对象
     */
    Image49791 uploadImage(Long organizationId, org.springframework.web.multipart.MultipartFile file, Long userId, String imageName, String info);

    /**
     * 代理下载图片
     *
     * @param imageUrl 图片URL
     * @param response HttpServletResponse
     * @param request HttpServletRequest
     */
    void proxyDownload(String imageUrl, HttpServletResponse response, HttpServletRequest request) throws IOException;


    /**
     * 获取上传的文件
     *
     * @param userId 用户ID
     * @param filename 文件名
     * @return 文件资源
     */
    ResponseEntity<Resource> getFile(Long userId, String filename) ;


    public Image49791 hanDeUpload(Long organizationId, String fileName,  MultipartFile file,Long userId, String info);

    public HttpServletResponse watermark(HttpServletResponse response,String imageurl);

    /**
     * 异步发送邮件通知
     *
     * @param imageId 图片ID
     */
    void sendViewEmailNotification(Long imageId);

    void updatePassStatus(Long instanceID);


    void updateFailStatus(Long instanceID);
}