package com.project.platform.mapper;

import com.project.platform.entity.User;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface UserMapper {
    //查询全部
    @Select("SELECT * FROM user")
    List<User> list();
    //根据用户名来查询
    @Select("SELECT * FROM user where username=#{username}")
    User selectByUsername(String username);
    //根据ID来查询
    @Select("SELECT * FROM user where id=#{id}")
    User selectById(Integer id);
    //根据电话来查询
    @Select("SELECT * FROM user where tel=#{tel}")
    User selectByTel(String tel);


    //新增
    int insert(User user);
}
