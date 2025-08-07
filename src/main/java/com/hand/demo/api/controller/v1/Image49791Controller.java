package com.hand.demo.api.controller.v1;

import io.choerodon.core.domain.Page;
import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.mybatis.pagehelper.annotation.SortDefault;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import io.choerodon.mybatis.pagehelper.domain.Sort;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.ApiOperation;
import org.hzero.boot.workflow.WorkflowClient;
import org.hzero.boot.workflow.dto.RunInstance;
import org.hzero.core.base.BaseController;
import org.hzero.core.util.Results;
import org.hzero.mybatis.helper.SecurityTokenHelper;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.hand.demo.app.service.Image49791Service;
import com.hand.demo.domain.entity.Image49791;
import com.hand.demo.domain.repository.Image49791Repository;

import org.springframework.web.multipart.MultipartFile;
import springfox.documentation.annotations.ApiIgnore;

import org.springframework.core.io.Resource;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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

    @Autowired
    private WorkflowClient workflowClient;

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

        image49791Service.view(id);
        // 异步发送邮件通知
        image49791Service.sendViewEmailNotification(id);
        return Results.success();
    }

    //下载图片次数加1
    @ApiOperation(value = "下载图片次数加1")
    @Permission(permissionPublic = true)
    @PostMapping("/{id}/download")
    public ResponseEntity<?> download(@PathVariable Long id) {

        image49791Service.download(id);

        return Results.success();
    }

    @ApiOperation(value = "代理下载图片")
    @Permission(permissionPublic = true)
    @GetMapping("/proxy-download")
    public void proxyDownload(@RequestParam String imageUrl, HttpServletResponse response,
                              HttpServletRequest request) throws IOException {

        image49791Service.proxyDownload(imageUrl, response, request);
    }

    @ApiOperation(value = "上传图片文件")
    @Permission(permissionPublic = true)
    @PostMapping("/upload")
    public ResponseEntity<?> uploadImage(
            @PathVariable Long organizationId,
            @RequestParam("file") MultipartFile file,
            @RequestParam("userId") Long userId,
            @RequestParam(value = "imageName", required = false) String imageName,
            @RequestParam(value = "info", required = false) String info) {

        Image49791 image = image49791Service.uploadImage(organizationId, file, userId, imageName, info);
        return Results.success(image);
    }

    @ApiOperation(value = "获取上传的文件")
    @Permission(permissionPublic = true)
    @GetMapping("/{userId}/{filename}")
    public ResponseEntity<Resource> getFile(@PathVariable Long userId, @PathVariable String filename) throws IOException {
        return image49791Service.getFile(userId, filename);
    }

    @ApiOperation(value = "汉得文件上传")
    @Permission(permissionPublic = true)
    @PostMapping("/hanDeUpload")
    public ResponseEntity<?> hanDeUpload(@PathVariable Long organizationId,
                                         @RequestParam(value = "fileName", required = false) String fileName,
                                         @RequestParam("file") MultipartFile file,
                                         @RequestParam("userId") Long userId,
                                         @RequestParam(value = "info", required = false) String info) {
        Image49791 image = image49791Service.hanDeUpload(organizationId, fileName, file, userId, info);
        return Results.success(image);
    }

    @ApiOperation(value = "对文件添加水印")
    @Permission(permissionPublic = true)
    @PostMapping("/watermark")
    public ResponseEntity<?> watermark(@RequestParam("imageurl") String imageurl,
                                       HttpServletResponse response
    ) {
        return Results.success(image49791Service.watermark(response, imageurl));
    }

    @ApiOperation(value = "更新图片状态通过")
    @Permission(level = ResourceLevel.ORGANIZATION,permissionPublic = true)
    @PostMapping("/updatePassStatus")
    public ResponseEntity<?> updatePassStatus(@RequestParam("instanceid") Long instanceid
                                         ) {
        image49791Service.updatePassStatus(instanceid);
        return Results.success();
    }

    @ApiOperation(value = "更新图片状态失败")
    @Permission(level = ResourceLevel.ORGANIZATION,permissionPublic = true)
    @PostMapping("/updateFailStatus")
    public ResponseEntity<?> updateFailStatus(@RequestParam("instanceid") Long instanceid
    ) {
        image49791Service.updateFailStatus(instanceid);
        return Results.success();
    }

    @ApiOperation(value = "图片上传工作流启动")
    @Permission(permissionPublic  = true)
    @PostMapping("/photoworkflow")
    public ResponseEntity<RunInstance> startInstanceByDeploymentId() {
        //return Results.success(workflowClient.startInstanceByFlowKeyWithMultipartFile(tenantId, flowKey, businessKey, dimension, starter, variableMap, fileList));
//        variableMap.put("DEMO_326", "1");
//        variableMap.put("applyDescription", "请假");
        HashMap<String, Object> variableMap = new HashMap<>();
        variableMap.put("employeeId", 49791L);
        variableMap.put("applyDescription","图片上传");
//        try{
//            workflowClient.startInstanceByFlowKeyWithMultipartFile(30L, "TEST_49791", "请假", "USER", "tyy测试(49791)", variableMap, fileList);
//        }catch (Exception e){
//            e.printStackTrace();
//        }

        return Results.success(workflowClient.startInstanceByFlowKey(30L, "49791", "2131", "USER", "49791", variableMap));
    }
}