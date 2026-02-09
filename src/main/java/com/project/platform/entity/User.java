package com.project.platform.entity;

public class User {
    // 用户唯一标识ID
    private String id;
    // 用户名（登录账号）
    private String username;
    // 密码（注意：实际项目中不应明文存储密码，应存储加密后的哈希值）
    private String password;
    // 用户昵称（显示名称）
    private String nickname;
    // 用户头像URL
    private String avatar_url;
    // 手机号码
    private String tel;
    // 电子邮箱
    private String email;
    // 用户状态
    private String status;
    // 创建时间（记录用户账号的创建时间）
    private String create_time;

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getAvatar_url() {
        return avatar_url;
    }

    public void setAvatar_url(String avatar_url) {
        this.avatar_url = avatar_url;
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

    public String getCreate_time() {
        return create_time;
    }

    public void setCreate_time(String create_time) {
        this.create_time = create_time;
    }
}
