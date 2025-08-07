package com.hand.demo.api.controller.v1;

import com.hand.demo.infra.util.ReportUntil;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;

import org.hzero.boot.report.constant.ExportType;
import org.hzero.core.base.BaseController;
import org.hzero.core.util.Results;
import com.hand.demo.app.service.ExampleService;
import com.hand.demo.config.SwaggerTags;
import com.hand.demo.domain.entity.Example;
import com.hand.demo.domain.repository.ExampleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.stream.Collectors;

/**
 * API接口
 */
@Api(tags = SwaggerTags.EXAMPLE)
@RestController("exampleController.v1")
@RequestMapping("/v1/example")
public class ExampleController extends BaseController {

    @Autowired
    private ExampleService exampleService;
    @Autowired
    private ExampleRepository exampleRepository;
    @Autowired
    private ReportUntil reportUntil;

    @ApiOperation(value = "根据ID获取")
    @Permission(level = ResourceLevel.SITE, permissionLogin = true)
    @ApiImplicitParams({
            @ApiImplicitParam(name = "id", value = "ID", paramType = "path")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Example> hello(@PathVariable Long id) throws IOException {
       // System.out.println(reportUntil.downloadReport(30L,"TEST-49791", ExportType.EXCEL_2007));

        reportUntil.downloadReport(30L,"TEST-49791", ExportType.EXCEL_2007);

        return Results.success(exampleRepository.selectByPrimaryKey(id));
    }

    @ApiOperation(value = "接口测试")
    @Permission(permissionPublic = true)
    @GetMapping("/interface")
    public ResponseEntity<?> interfaceTest() {
        return Results.success(exampleService.interfaceTest());
    }






}