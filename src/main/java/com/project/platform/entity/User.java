package com.project.platform.entity;

import java.time.LocalDateTime;

public class User {
    // 用户唯一标识ID
    private Integer id;
    // 用户名（登录账号）
    private String username;
    // 密码（注意：实际项目中不应明文存储密码，应存储加密后的哈希值）
    private String password;
    // 用户昵称（显示名称）
    private String nickname;
    // 用户头像URL
    private String avatarUrl;
    // 手机号码
    private String tel;
    // 电子邮箱
    private String email;
    // 用户状态
    private String status;
    // 创建时间（记录用户账号的创建时间）
    private LocalDateTime createTime;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public String getAvatarUrl() {
        return avatarUrl;
    }

    public void setAvatarUrl(String avatarUrl) {
        this.avatarUrl = avatarUrl;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
}
