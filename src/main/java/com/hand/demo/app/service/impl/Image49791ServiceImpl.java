package com.hand.demo.app.service.impl;

import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.Image49791Service;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.Image49791;
import com.hand.demo.domain.repository.Image49791Repository;
import com.hand.demo.infra.util.FileUploadUtil;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 图片表(Image49791)应用服务
 *
 * @author
 * @since 2025-07-24 15:34:25
 */
@Service
public class Image49791ServiceImpl implements Image49791Service {

    private static final String UPLOAD_DIR = "C:\\work\\日志\\7月15\\hand-train-tyy\\images";

    @Autowired
    private Image49791Repository image49791Repository;

    // 创建RestTemplate用于外部请求
    private final RestTemplate externalRestTemplate = new RestTemplate();

    @Override
    public Page<Image49791> selectList(PageRequest pageRequest, Image49791 image49791) {
        return PageHelper.doPageAndSort(pageRequest, () -> image49791Repository.selectList(image49791));
    }

    @Override
    public void saveData(List<Image49791> image49791s) {
        List<Image49791> insertList = image49791s.stream().filter(line -> line.getId() == null).collect(Collectors.toList());
        List<Image49791> updateList = image49791s.stream().filter(line -> line.getId() != null).collect(Collectors.toList());
        image49791Repository.batchInsertSelective(insertList);
        image49791Repository.batchUpdateByPrimaryKeySelective(updateList);
    }

    @Override
    public List<Image49791> queryByUserId(Long userId) {
        //新建一个图片
        Image49791 image49791 = new Image49791();

        image49791.setUserId(userId);
        return image49791Repository.selectList(image49791);
    }

    @Override
    public void view(Long id) {
        Image49791 image49791 = image49791Repository.selectByPrimary(id);

        // 增加查看次数
        Integer currentView = image49791.getView();
        image49791.setView(currentView == null ? 1 : currentView + 1);

        image49791Repository.updateByPrimaryKey(image49791);
    }

    @Override
    public void download(Long id) {
        Image49791 image49791 = image49791Repository.selectByPrimary(id);

        // 增加下载次数
        Integer currentDownload = image49791.getDownloadcount();
        image49791.setDownloadcount(currentDownload == null ? 1 : currentDownload + 1);

        image49791Repository.updateByPrimaryKey(image49791);
    }

    @Override
    public Image49791 uploadImage(Long organizationId, MultipartFile file, Long userId, String imageName, String info) throws IOException {
        // 上传文件并获取URL和实际文件路径
        String[] result = FileUploadUtil.uploadFile(file, userId);
        String imageUrl = result[0];
        String filepath = result[1];

        // 创建Image49791实体
        Image49791 image = new Image49791();
        image.setTenantId(organizationId);
        image.setUserId(userId);
        image.setImageName(imageName != null ? imageName : file.getOriginalFilename());
        image.setImageType(file.getContentType());
        image.setImageUrl(imageUrl);
        image.setFilepath(filepath);
        image.setInfo(info);

        // 保存到数据库
        List<Image49791> imageList = new ArrayList<>();
        imageList.add(image);
        saveData(imageList);

        return image;
    }

    @Override
    public void proxyDownload(String imageUrl, HttpServletResponse response, HttpServletRequest request) throws IOException {
        try {
            // 直接创建请求头，不从请求中获取Authorization头
            HttpHeaders headers = new HttpHeaders();

            // 创建HttpEntity
            HttpEntity<?> entity = new HttpEntity<>(headers);

            // 使用externalRestTemplate获取图片数据
            ResponseEntity<byte[]> imageResponse = externalRestTemplate.exchange(imageUrl, HttpMethod.GET, entity, byte[].class);

            if (imageResponse.getStatusCode() == HttpStatus.OK) {
                // 设置响应头
                HttpHeaders responseHeaders = imageResponse.getHeaders();
                responseHeaders.forEach((key, value) -> {
                    if (!key.equals("Transfer-Encoding")) { // 排除Transfer-Encoding头
                        response.setHeader(key, String.join(",", value));
                    }
                });

                // 设置内容长度
                byte[] body = imageResponse.getBody();
                if (body != null) {
                    response.setContentLength(body.length);
                    // 写入响应
                    response.getOutputStream().write(body);
                }
            } else {
                response.setStatus(imageResponse.getStatusCodeValue());
            }
        } catch (Exception e) {
            response.setStatus(HttpStatus.INTERNAL_SERVER_ERROR.value());
            response.getWriter().write("Error downloading image: " + e.getMessage());
        }
    }

    @Override
    public ResponseEntity<Resource> getFile(Long userId, String filename) throws IOException {
        try {
            // 修正文件路径构建
            Path file = Paths.get(UPLOAD_DIR, userId.toString(), filename);
            Resource resource = new UrlResource(file.toUri());

            if (resource.exists() || resource.isReadable()) {
                // 确定内容类型
                String contentType = "application/octet-stream";
                if (filename.endsWith(".jpg") || filename.endsWith(".jpeg")) {
                    contentType = "image/jpeg";
                } else if (filename.endsWith(".png")) {
                    contentType = "image/png";
                } else if (filename.endsWith(".gif")) {
                    contentType = "image/gif";
                }

                return ResponseEntity.ok()
                        .contentType(MediaType.parseMediaType(contentType))
                        .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                throw new RuntimeException("文件不存在或无法读取");
            }
        } catch (Exception e) {
            throw new RuntimeException("文件访问失败: " + e.getMessage());
        }
    }
}