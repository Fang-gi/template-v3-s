package com.project.platform.service;

import com.project.platform.entity.User;

import java.util.List;

public interface UserService extends CommonService{
    //列表返回
    List<User> list();

    //通过ID来查
    User selectById(Integer id);

    //通过username来查
    User selectByUsername(String username);


}
