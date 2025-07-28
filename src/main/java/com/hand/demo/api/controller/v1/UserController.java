package com.hand.demo.api.controller.v1;

import com.hand.demo.api.dto.UserHomePageInfoDTO;
import com.hand.demo.app.service.UserService;
import com.hand.demo.config.SwaggerTags;
import com.hand.demo.domain.entity.User;
import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.swagger.annotation.Permission;
import io.swagger.annotations.Api;
import org.hzero.core.helper.LanguageHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Api(tags = SwaggerTags.EXAMPLE)
@RestController("userController.v1")
@RequestMapping("/v1/{organizationId}/users")
public class UserController {

    @Autowired
    private UserService userService;


    @PostMapping
    @Permission(level = ResourceLevel.SITE)
    public void createUser(@RequestBody User user) {
        userService.createUser(user);
    }

    // 更新用户
    @Permission(level = ResourceLevel.SITE)
    @PutMapping
    public void updateUser(@RequestBody User user) {
        userService.updateUser(user);
    }

    // 删除用户
    @Permission(level = ResourceLevel.SITE)
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }

    // 查询单个用户
    @Permission(level = ResourceLevel.SITE)
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @Permission(level = ResourceLevel.SITE)
    @GetMapping("/list")
    public List<User> getAllUsers() {

        return userService.getAllUsers();
    }

    @Permission(level = ResourceLevel.SITE)
    @GetMapping("/{userId}/home")
    public UserHomePageInfoDTO getUserHomePage(@PathVariable Long userId) {
        return userService.getUserHomePageInfo(userId);
    }


}
