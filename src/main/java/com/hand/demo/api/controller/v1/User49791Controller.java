package com.hand.demo.api.controller.v1;

import io.choerodon.core.domain.Page;
import io.choerodon.core.exception.CommonException;
import io.choerodon.core.iam.ResourceLevel;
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
//        List<LovValueDTO> lovValueDTOS = lovAdapter.queryLovValue("HAND-49791", DetailsHelper.getUserDetails().getTenantId());
//        System.out.println(lovValueDTOS);
        Page<User49791> list = user49791Service.selectList(pageRequest, user49791);

//        List<String> code = codeRuleBuilder.batchGenerateCode(50, "49791_CODERULE", null);
//        System.out.println(code);
//
//        LanguageHelper.language("en_US");
//        LanguageHelper.setDefaultLanguage("en_US");
//        System.out.println(LanguageHelper.getDefaultLanguage());
//
//        String ms = MessageAccessor.getMessageLocal("tyy.info.user.registerSuccess",languageHelper.locale()).getDesc();
//        Locale locale = new Locale("en","US");
//
//
//        String ms1 = MessageAccessor.getMessageLocal("tyy.info.user.registerSuccess",locale).getDesc();
//
//        String ms2 = MessageAccessor.getMessage("tyy.info.user.list.success").getDesc();
//
//        System.out.println(ms1);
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
        // SecurityTokenHelper.validTokenIgnoreInsert(user49791s);

        List<User49791> result = user49791Service.saveUsers(organizationId, user49791s);

        return Results.success(result);
    }




    @ApiOperation(value = "用户登录")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @PostMapping("/login")
    public ResponseEntity<User49791> login(@RequestBody User49791 user) {

        User49791 existUser = user49791Service.login(user);

//        User49791 loginUser = new User49791();
//        loginUser.setUserName(user.getUserName());
//        loginUser.setTenantId(1L); // 登录时租户ID为0
//        Page<User49791> userList = user49791Service.selectList(new PageRequest(), loginUser);
//
//        if (userList.getContent().isEmpty()) {
//            throw new CommonException("用户不存在");
//        }
//
//        User49791 existingUser = userList.getContent().get(0);
//        // 实际应用中应该使用加密密码比较
//        // if (!passwordEncoder.matches(user.getUserPassword(), existingUser.getUserPassword())) {
//        if (!existingUser.getUserPassword().equals(user.getUserPassword())) {
//            throw new CommonException("密码错误");
//        }
        return Results.success(existUser);
    }

    @ApiOperation(value = "删除用户个人表")
    @Permission(level = ResourceLevel.ORGANIZATION)
    @DeleteMapping
    public ResponseEntity<?> remove(@RequestBody List<User49791> user49791s) {
        // SecurityTokenHelper.validToken(user49791s);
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
}