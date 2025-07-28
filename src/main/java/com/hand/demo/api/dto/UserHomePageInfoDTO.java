package com.hand.demo.api.dto;

import com.hand.demo.domain.entity.Image;
import com.hand.demo.domain.entity.User;

import java.util.List;

public class UserHomePageInfoDTO {
    private User user;
    private List<Image> recentImages;

    // 构造方法、Getter 和 Setter
    public UserHomePageInfoDTO(User user, List<Image> recentImages) {
        this.user = user;
        this.recentImages = recentImages;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Image> getRecentImages() {
        return recentImages;
    }

    public void setRecentImages(List<Image> recentImages) {
        this.recentImages = recentImages;
    }
}
