package com.hand.demo.infra.util;


import com.hand.demo.domain.entity.Image49791;
import com.hand.demo.domain.repository.Image49791Repository;
import com.hand.demo.infra.constant.File;
import io.choerodon.core.oauth.CustomUserDetails;
import io.choerodon.core.oauth.DetailsHelper;
import org.hzero.boot.file.FileClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Collection;
import java.util.Map;

@Component
public class HandFileUtil {

    @Autowired
    private  FileClient fileClient; // 假设这是您的文件客户端

    @Autowired
    private  Image49791Repository image49791Repository; // 假设这是您的图片仓库

    /**
     * 上传文件到指定位置
     *
     * @param organizationId 组织ID
     * @param fileName       文件名
     * @param file           文件对象
     * @param userId         用户ID
     * @param info           文件信息
     * @return Image49791    图片对象
     * @throws IOException   IO异常
     */
    public  Image49791 hanDeUpload(Long organizationId, String fileName, MultipartFile file, Long userId, String info) throws IOException {
        CustomUserDetails self = DetailsHelper.getUserDetails();
        // 桶名,在"文件上传配置"中配置的"分组"
        String bucketName = File.BUCKET_NAME;
        // 目录，在"文件上传配置"中配置的"上传目录"
        String directory = File.DIRECTORY;
        // 附件UUID
        String attachmentUUID = fileClient.getAttachmentUUID(organizationId);

        /* String fileType = "FileType.Image.JPG";*/
        // 存储配置编码,在"文件存储配置"中配置的"存储编码"
        String storageCode = File.STORAFE_CODE;
        // 按实际情况填充文件字节流
        byte[] bytes = file.getBytes();

        String fileType = file.getContentType();

        String s = fileClient.uploadAttachment(30L, bucketName, directory, attachmentUUID, fileName, fileType, storageCode, bytes);

        // 使用新方法创建Image49791实体
        Image49791 image = createImageEntity(organizationId, fileName, file, userId, s, info,null);
       // image49791Repository.insertSelective(image);

        return image;
    }

    /**
     * 为图片添加水印
     *
     * @param response  HttpServletResponse对象
     * @param imageurl  图片URL
     * @return HttpServletResponse 响应对象
     */
    public  HttpServletResponse watermark(HttpServletResponse response, String imageurl) {
        // 桶名,在"文件上传配置"中配置的"分组"
        String bucketName = File.BUCKET_NAME;
        //存储编码
        String storageCode = File.STORAFE_CODE;
        // 水印配置编码
        String watermarkCode = File.WATERMARK_CODE;


        feign.Response feignResponse = fileClient.watermarkByUrl(30L, bucketName, storageCode, imageurl, watermarkCode);

        Map<String, Collection<String>> headers = feignResponse.headers();


        // 设置 Content-Type
        Collection<String> contentType = headers.get("Content-Type");
        if (contentType != null && !contentType.isEmpty()) {

            response.setContentType(contentType.iterator().next());
        }

        // 设置 Content-Disposition
        Collection<String> contentDisposition = headers.get("Content-Disposition");
        if (contentDisposition != null && !contentDisposition.isEmpty()) {
            response.setHeader("Content-Disposition", contentDisposition.iterator().next());
        }

        // 可选：设置 Content-Length
        Collection<String> contentLength = headers.get("Content-Length");
        if (contentLength != null && !contentLength.isEmpty()) {
            response.setHeader("Content-Length", contentLength.iterator().next());
        }

        // 写入文件内容
        InputStream inputStream = null;
        OutputStream outputStream = null;

        try {
            inputStream = feignResponse.body().asInputStream();
            outputStream = response.getOutputStream();

            byte[] buffer = new byte[8192];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            outputStream.flush();
        } catch (IOException e) {
            throw new RuntimeException("文件下载失败", e);
        } finally {
            try {
                if (inputStream != null) inputStream.close();
            } catch (IOException ignored) {}
            try {
                if (outputStream != null) outputStream.close();
            } catch (IOException ignored) {}
        }

        return response;
    }
    public  Image49791 createImageEntity(Long organizationId, String fileName, MultipartFile file, Long userId, String imageUrl, String info,String path) {
        Image49791 image = new Image49791();
        image.setTenantId(organizationId);
        image.setUserId(userId);
        image.setImageName(fileName != null ? fileName : file.getOriginalFilename());
        image.setImageType(file.getContentType());
        image.setImageUrl(imageUrl);
        image.setFilepath(path);
        image.setInfo(info);
        return image;
    }
}