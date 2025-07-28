package com.hand.demo.api.controller.v1;

import com.hand.demo.app.service.ImageService;
import com.hand.demo.domain.entity.Image;
import io.choerodon.core.iam.ResourceLevel;
import io.choerodon.swagger.annotation.Permission;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/{organizationId}/images")
public class ImageController {

    @Autowired
    private ImageService imageService;

    // 按用户 ID 查询图片
    @GetMapping("/user")
    @Permission(level = ResourceLevel.SITE)
    public List<Image> getImagesByUserId(@RequestParam Long userId) {
        return imageService.getImagesByUserId(userId);
    }

    // 按图片名称模糊查询
    @GetMapping("/search")
    @Permission(level = ResourceLevel.SITE)
    public List<Image> searchImagesByName(@RequestParam String name) {
        return imageService.searchImagesByName(name);
    }

    // 按 ID 查询单个图片
    @GetMapping("/{id}")
    @Permission(level = ResourceLevel.SITE)
    public Image getImageById(@PathVariable Long id) {
        return imageService.getImageById(id);
    }
}

