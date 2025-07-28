package com.hand.demo.api.controller.v1;

import com.hand.demo.infra.util.FileUploadUtil;
import io.choerodon.core.domain.Page;
import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.mybatis.pagehelper.annotation.SortDefault;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import io.choerodon.mybatis.pagehelper.domain.Sort;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.ApiOperation;
import org.hzero.core.base.BaseController;
import org.hzero.core.util.Results;
import org.hzero.mybatis.helper.SecurityTokenHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.UrlResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.hand.demo.app.service.Image49791Service;
import com.hand.demo.domain.entity.Image49791;
import com.hand.demo.domain.repository.Image49791Repository;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import org.springframework.core.io.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * 图片表(Image49791)表控制层
 *
 * @author
 * @since 2025-07-24 15:34:25
 */

@RestController("image49791Controller.v1")
@RequestMapping("/v1/{organizationId}/image49791s")
public class Image49791Controller extends BaseController {

    @Autowired
    private Image49791Repository image49791Repository;

    @Autowired
    private Image49791Service image49791Service;

    @ApiOperation(value = "图片表列表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping
    public ResponseEntity<Page<Image49791>> list(Image49791 image49791, @PathVariable Long organizationId,
                                                 @ApiIgnore @SortDefault(value = Image49791.FIELD_ID,
                                                         direction = Sort.Direction.DESC) PageRequest pageRequest) {
        Page<Image49791> list = image49791Service.selectList(pageRequest, image49791);
        return Results.success(list);
    }

    @ApiOperation(value = "图片表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @GetMapping("/{id}/detail")
    public ResponseEntity<Image49791> detail(@PathVariable Long id) {
        Image49791 image49791 = image49791Repository.selectByPrimary(id);
        return Results.success(image49791);
    }

    @ApiOperation(value = "创建或更新图片表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping
    public ResponseEntity<List<Image49791>> save(@PathVariable Long organizationId, @RequestBody List<Image49791> image49791s) {
        validObject(image49791s);

        image49791s.forEach(item -> item.setTenantId(organizationId));
        image49791Service.saveData(image49791s);
        return Results.success(image49791s);
    }

    @ApiOperation(value = "删除图片表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<Image49791> image49791s) {
        SecurityTokenHelper.validToken(image49791s);
        image49791Repository.batchDeleteByPrimaryKey(image49791s);
        return Results.success();
    }

    //查看图片次数加1
    @ApiOperation(value = "查看图片次数加1")
    @Permission(permissionPublic = true)
    @PostMapping("/{id}/view")
    public ResponseEntity<?> view(@PathVariable Long id) {
//        Image49791 image49791 = image49791Repository.selectByPrimary(id);
//        image49791.setView(image49791.getView() + 1);
//        List<Image49791> image49791sList = new ArrayList<>();
//        image49791sList.add(image49791);
//        image49791Repository.batchSave(image49791sList);





//        // 检查对象是否存在
//        if (image49791 == null) {
//            return Results.invalid("图片不存在");
//        }
//        Image49791 image49791 = image49791Repository.selectByPrimary(id);
//        // 增加查看次数
//        Integer currentView = image49791.getView();
//        image49791.setView(currentView == null ? 1 : currentView + 1);
//
//        image49791Repository.updateByPrimaryKey(image49791);

        image49791Service.view(id);

        return Results.success();
    }


    //下载图片次数加1
    @ApiOperation(value = "下载图片次数加1")
    @Permission(permissionPublic = true)
    @PostMapping("/{id}/download")
    public ResponseEntity<?> download(@PathVariable Long id) {

        image49791Service.download(id);
//        Image49791 image49791 = image49791Repository.selectByPrimary(id);
//
//        // 增加下载次数
//        Integer currentDownload = image49791.getDownloadcount();
//        image49791.setDownloadcount(currentDownload == null ? 1 : currentDownload + 1);
//
//        image49791Repository.updateByPrimaryKey(image49791);

        return Results.success();
    }


    @Autowired
    private RestTemplate restTemplate;

    private final RestTemplate externalRestTemplate;

    public Image49791Controller(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
        // Create a separate RestTemplate for external requests
        this.externalRestTemplate = new RestTemplate();
    }

    @ApiOperation(value = "代理下载图片")
    @Permission(permissionPublic = true)
    @GetMapping("/proxy-download")
    public void proxyDownload(@RequestParam String imageUrl, HttpServletResponse response,
                              HttpServletRequest request) throws IOException {


        try {
            // Use externalRestTemplate for external URLs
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


    // 在类中添加新的接口方法
    // 在类中添加新的接口方法
    @ApiOperation(value = "上传图片文件")
    @Permission(permissionPublic = true)
    @PostMapping("/upload")
    public ResponseEntity<?> uploadImage(
            @PathVariable Long organizationId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("userId") Long userId,
            @RequestParam(value = "imageName", required = false) String imageName,
            @RequestParam(value = "info", required = false) String info) {

        try {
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
            image49791Service.saveData(imageList);

            return Results.success(image);
        } catch (IOException e) {
            return Results.invalid("文件上传失败: " + e.getMessage());
        }
    }

    private static final String UPLOAD_DIR = "C:\\work\\日志\\7月15\\hand-train-tyy\\images";

    @ApiOperation(value = "获取上传的文件")
    @Permission(permissionPublic = true)
    @GetMapping("/{userId}/{filename}")
    public ResponseEntity<Resource> getFile(@PathVariable Long userId, @PathVariable String filename) throws IOException {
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