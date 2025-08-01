package com.hand.demo.api.controller.v1;

import io.choerodon.core.domain.Page;
import io.choerodon.core.exception.CommonException;
import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.core.oauth.CustomUserDetails;
import io.choerodon.mybatis.pagehelper.PageHelper;
import io.choerodon.mybatis.pagehelper.annotation.SortDefault;
import io.choerodon.mybatis.pagehelper.domain.PageRequest;
import io.choerodon.mybatis.pagehelper.domain.Sort;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.ApiOperation;
import org.hzero.boot.platform.lov.annotation.ProcessLovValue;
import org.hzero.boot.platform.lov.dto.LovValueDTO;
import org.hzero.core.base.BaseConstants;
import org.hzero.core.base.BaseController;

import org.hzero.core.helper.LanguageHelper;
import org.hzero.core.message.MessageAccessor;
import org.hzero.core.util.*;
import org.hzero.mybatis.helper.SecurityTokenHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.hand.demo.app.service.User49791Service;
import com.hand.demo.app.service.Image49791Service;
import com.hand.demo.domain.entity.User49791;
import com.hand.demo.domain.entity.Image49791;
import com.hand.demo.domain.repository.User49791Repository;
import springfox.documentation.annotations.ApiIgnore;
import org.hzero.boot.platform.lov.adapter.LovAdapter;
import io.choerodon.core.oauth.DetailsHelper;
import org.hzero.boot.platform.code.builder.CodeRuleBuilder;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.HashMap;
import java.util.Random;

import static org.hzero.core.helper.LanguageHelper.language;

/**
 * 用户个人表(User49791)表控制层
 *
 * @author
 * @since 2025-07-16 17:14:15
 */

@RestController("user49791Controller.v1")
@RequestMapping("/v1/{organizationId}/user49791s")
public class User49791Controller extends BaseController {

    @Autowired
    private User49791Repository user49791Repository;

    @Autowired
    private User49791Service user49791Service;

    // 新增图片服务依赖注入
    @Autowired
    private Image49791Service image49791Service;

    @Autowired
    private LovAdapter lovAdapter;

    @Autowired
    private CodeRuleBuilder codeRuleBuilder;
    @Autowired
    private io.choerodon.mybatis.helper.LanguageHelper languageHelper;


    @ApiOperation(value = "用户个人表列表")
    @Permission(permissionPublic = true)
    @GetMapping
    public ResponseEntity<Page<User49791>> list(User49791 user49791, @PathVariable Long organizationId,
                                                @ApiIgnore @SortDefault(value = User49791.FIELD_ID,
                                                        direction = Sort.Direction.DESC) PageRequest pageRequest) {

        Page<User49791> list = user49791Service.selectList(pageRequest, user49791);


        return Results.success(list);
    }

    @ApiOperation(value = "用户个人表明细")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @ProcessLovValue(targetField = {BaseConstants.FIELD_BODY})
    @GetMapping("/{id}/detail")
    public ResponseEntity<User49791> detail(@PathVariable Long id) {
        User49791 user49791 = user49791Repository.selectByPrimary(id);

        return Results.success(user49791);
    }

    @ApiOperation(value = "创建或更新用户个人表")
    @Permission(permissionPublic = true)
    @PostMapping
    public ResponseEntity<List<User49791>> save(@PathVariable Long organizationId, @RequestBody List<User49791> user49791s) {
        validObject(user49791s);

        List<User49791> result = user49791Service.saveUsers(organizationId, user49791s);

        return Results.success(result);
    }




    @ApiOperation(value = "用户登录")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping("/login")
    public ResponseEntity<User49791> login(@RequestBody User49791 user) {

        User49791 existUser = user49791Service.login(user);


        return Results.success(existUser);
    }

    @ApiOperation(value = "删除用户个人表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<User49791> user49791s) {

        user49791Repository.batchDeleteByPrimaryKey(user49791s);
        return Results.success();
    }

    // 新增：依据用户ID查询图片列表接口
    @ApiOperation(value = "依据用户ID查询图片列表")
    @Permission(permissionPublic = true)
    @GetMapping("/{userId}/images")
    public ResponseEntity<List<Image49791>> queryImagesByUserId(
            @PathVariable Long organizationId,
            @PathVariable Long userId) {

        List<Image49791> images = image49791Service.queryByUserId(userId);

        return Results.success(images);
    }

    // 新增：生成数学计算验证码接口
    @ApiOperation(value = "生成数学计算验证码")
    @Permission(permissionPublic = true)
    @GetMapping("/captcha")
    public ResponseEntity<Map<String, Object>> generateCaptcha() {
        Map<String, Object> captchaData = user49791Service.generateCaptcha();
        return Results.success(captchaData);
    }

    //获取当前登录用户
    @ApiOperation(value = "获取当前登录用户")
    @Permission(permissionPublic = true)
    @GetMapping("/customUserdetails")
    public  ResponseEntity<?>getCustomUserdetails() {
        CustomUserDetails self =  user49791Service.getCustomUserdetails();
        return Results.success(self);
    }

    // 发送邮箱
    @ApiOperation(value = "发送邮箱")
    @Permission(permissionPublic = true)
    @PostMapping("/sendEmail")
    public ResponseEntity<?> sendEmail(@RequestParam("option") String option,
                                       @RequestParam(value = "role",required = false) int role,
                                       @RequestParam(value = "username",required = false) String username,
                                       @RequestParam(value = "imagename",required = false) String imagename
    ) {
            user49791Service.sendEmail(option,role,username,imagename);
            return Results.success();
    }

    //切换本地语言
    @ApiOperation(value = "切换本地语言")
    @Permission(permissionPublic = true)
    @GetMapping("/language/{option}/{userId}")
    public ResponseEntity<User49791> language(@PathVariable String option,
                                      @PathVariable Long userId) {
        return Results.success(user49791Service.changeLanguage(option, userId));
    }

}