package com.hand.demo.api.controller.v1;

import io.choerodon.core.domain.Page;
import io.choerodon.core.oauth.DetailsHelper;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.ApiOperation;
import org.hzero.boot.workflow.WorkflowClient;
import org.hzero.boot.workflow.dto.PersonalTodoDTO;
import org.hzero.boot.workflow.dto.RunCommentTemplateDTO;
import org.hzero.boot.workflow.dto.RunInstance;
import org.hzero.boot.workflow.dto.RunTaskHistory;
import org.hzero.core.util.Results;
import org.hzero.starter.keyencrypt.core.Encrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController("WorkFlowController.v1")
@RequestMapping("/v1/{organizationId}/workflow")
public class WorkFlowController {

    @Autowired
    private WorkflowClient workflowClient;



    @ApiOperation(value = "部署ID启动流程实例")
    @Permission(permissionPublic  = true)
    @PostMapping("/startInstanceByDeploymentId")
    public ResponseEntity<RunInstance> startInstanceByDeploymentId(@PathVariable("organizationId") Long tenantId,
                                                                   @RequestParam("flowKey")  String flowKey,
                                                                   @RequestParam("businessKey") String businessKey,
                                                                   @RequestParam("dimension") String dimension,
                                                                   @RequestParam("starter") String starter,
                                                                   @RequestParam(required = false) Map<String, Object> variableMap,
                                                                   @RequestPart(value = "file",required = false) List<MultipartFile> fileList) {
        //return Results.success(workflowClient.startInstanceByFlowKeyWithMultipartFile(tenantId, flowKey, businessKey, dimension, starter, variableMap, fileList));
//        variableMap.put("DEMO_326", "1");
//        variableMap.put("applyDescription", "请假");
        variableMap.put("employeeId", 49791L);
        variableMap.put("applyDescription","图片上传");
//        try{
//            workflowClient.startInstanceByFlowKeyWithMultipartFile(30L, "TEST_49791", "请假", "USER", "tyy测试(49791)", variableMap, fileList);
//        }catch (Exception e){
//            e.printStackTrace();
//        }

        return Results.success(workflowClient.startInstanceByFlowKey(30L, "49791", "2131", "USER", "49791", variableMap));
    }

    @ApiOperation(value = "我发起流程列表")
    @Permission(permissionPublic = true)
    @PostMapping("/submittedPage")
    public ResponseEntity<Page<PersonalTodoDTO.SubmittedDTO>> submittedPage(@PathVariable("organizationId") Long tenantId,
                                                                            @RequestParam("page") Integer page,
                                                                            @RequestParam("size") Integer size,
                                                                            PersonalTodoDTO.PersonalTodoQueryDTO queryDTO) {
        return Results.success(workflowClient.submittedPage(tenantId,page,size,queryDTO));
    }

    @ApiOperation(value = "流程审批历史")
    @Permission(permissionPublic = true)
    @PostMapping("/approveHistory")
    public ResponseEntity<List<RunTaskHistory>> approveHistory(@PathVariable("organizationId") Long tenantId,
                                                               @Encrypt @RequestParam Long instanceId) {
        return Results.success(workflowClient.approveHistory(tenantId,instanceId));
    }

//taskId:2520
    @ApiOperation(value = "我的待办-审批通过")
    @Permission(permissionPublic = true)
    @PostMapping("/approve")
    public ResponseEntity<Void> approve(@PathVariable("organizationId") Long tenantId,
                                        @Encrypt @RequestParam(value = "taskIds", required = false) List<Long> taskIds,
                                        @RequestParam String comment) {
        return Results.success(workflowClient.approve(tenantId, taskIds ,comment));
    }

    @ApiOperation(value = "我的待办-审批拒绝")
    @Permission(permissionPublic = true)
    @PostMapping("/reject")
    public ResponseEntity<Void> reject(@PathVariable("organizationId") Long tenantId,
                                       @Encrypt @RequestParam(value = "taskIds", required = false) List<Long> taskIds,
                                       @RequestParam String comment) {
        return Results.success(workflowClient.reject(tenantId, taskIds ,comment));
    }


}
