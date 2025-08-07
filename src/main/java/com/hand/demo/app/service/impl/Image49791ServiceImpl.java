package com.hand.demo.app.service.impl;

import com.hand.demo.domain.entity.User49791;
import com.hand.demo.domain.repository.User49791Repository;
import com.hand.demo.infra.constant.Email;
import com.hand.demo.infra.constant.File;
import com.hand.demo.infra.util.EmailUtil;
import com.hand.demo.infra.util.HandFileUtil;
import feign.Response;
import io.choerodon.core.domain.Page;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import org.hzero.boot.workflow.WorkflowClient;
import org.hzero.boot.workflow.dto.RunInstance;
import org.hzero.core.util.Results;
import org.springframework.beans.factory.annotation.Autowired;
import com.hand.demo.app.service.Image49791Service;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import com.hand.demo.domain.entity.Image49791;
import com.hand.demo.domain.repository.Image49791Repository;
import com.hand.demo.infra.util.FileUploadUtil;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;
import org.hzero.boot.file.FileClient;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 图片表(Image49791)应用服务
 *
 * @author
 * @since 2025-07-24 15:34:25
 */
@Service
public class Image49791ServiceImpl implements Image49791Service {

    //private static final String UPLOAD_DIR = "C:\\work\\日志\\7月15\\hand-train-tyy\\images";

    @Autowired
    private Image49791Repository image49791Repository;

    @Autowired
    private FileClient fileClient;

    // 创建RestTemplate用于外部请求
    private final RestTemplate externalRestTemplate = new RestTemplate();

    @Autowired
    private HandFileUtil handFileUtil;

    @Autowired
    private User49791Repository user49791Repository;


    @Autowired
    private EmailUtil emailUtil;


    @Autowired
    private WorkflowClient workflowClient;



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
    public Image49791 uploadImage(Long organizationId, MultipartFile file, Long userId, String imageName, String info)  {

        try {
            // 上传文件并获取URL和实际文件路径
            String[] result = FileUploadUtil.uploadFile(file, userId);
            String imageUrl = result[0];
            String filepath = result[1];
            Image49791 image = handFileUtil.createImageEntity(organizationId, imageName, file, userId, imageUrl,info,filepath);

            return image;
        } catch (IOException e) {
            throw new RuntimeException("文件上传失败", e);
        }
    }

    @Override
    public void proxyDownload(String imageUrl, HttpServletResponse response, HttpServletRequest request)  {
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
            try {
                response.getWriter().write("Error downloading image: " + e.getMessage());
            } catch (IOException ioException) {
                // 如果写入响应也失败，记录日志但不抛出异常
                // 可以使用日志框架记录: log.error("Failed to write error message to response", ioException);
                ioException.printStackTrace();
            }
        }
    }

    @Override
    public ResponseEntity<Resource> getFile(Long userId, String filename) {
        try {
            // 修正文件路径构建
            Path file = Paths.get(File.UPLOAD_DIR, userId.toString(), filename);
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

    @Override
    public Image49791 hanDeUpload(Long organizationId, String fileName, MultipartFile file,Long userId, String info) {
        Map<String, Object> variableMap = new HashMap<>();
        Image49791 image;
        try {
            image = handFileUtil.hanDeUpload(organizationId, fileName, file, userId, info);
        } catch (IOException e) {
            throw new RuntimeException("文件上传失败", e);
        }
        variableMap.put("employeeId", 49791L);
        variableMap.put("applyDescription","图片上传");
        List<MultipartFile> fileList = new ArrayList<>();
        fileList.add(file);
        String bussinessKey = UUID.randomUUID().toString();
        RunInstance it = workflowClient.startInstanceByFlowKeyWithMultipartFile(30L, "49791", bussinessKey, "EMPLOYEE", "49791", variableMap, fileList);
        image.setInstanceapprovestatus("0");
        image.setInstanceid(it.getInstanceId());
        image49791Repository.insertSelective(image);

        return image;
    }

    @Override
    public HttpServletResponse watermark(HttpServletResponse response, String imageurl){

        return handFileUtil.watermark(response, imageurl);

    }


    @Async("taskExecutor")
    @Override
    public void sendViewEmailNotification(Long imageId) {
        // 获取图片信息
        Image49791 image = image49791Repository.selectByPrimary(imageId);
        if (image != null) {
            // 获取用户信息
            User49791 user = user49791Repository.selectByPrimary(image.getUserId());
            if (user != null && user.getRole() != null && user.getRole() == 1) { // 假设role=1是管理员
                // 发送邮件
                emailUtil.email("view", user.getRole(), user.getUserName(), image.getImageName());
            }
        }
    }

    @Override
    public void updatePassStatus(Long instanceid) {
        //依据imgaId查询，同时将其instanceapprovestatus修改为status
        Image49791 image = new Image49791();
        image.setInstanceid(instanceid);
        List<Image49791> image1 = image49791Repository.selectList(image);

        Image49791 imageAns = image1.get(0);
       imageAns.setInstanceapprovestatus("1");

        image49791Repository.updateByPrimaryKey(imageAns);
    }

//    public void selectByInstanceid(Long instanceid) {
//       List<Image49791> image49791List = image49791Repository.selectList();
//
//    }

    @Override
    public void updateFailStatus(Long instandId) {
        //依据imgaId查询，同时将其instanceapprovestatus修改为status
        Image49791 image = new Image49791();
        image.setInstanceid(instandId);
        List<Image49791> image1 = image49791Repository.selectList(image);

        Image49791 imageAns = image1.get(0);
        imageAns.setInstanceapprovestatus("-1");

        image49791Repository.updateByPrimaryKey(imageAns);
    }


}