package com.project.platform.mapper;

import com.project.platform.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

public interface UserMapper {
    //分页查询
    List<User> queryPage( @Param("offset")Integer offset,  @Param("pageSize")Integer pageSize, @Param("query")Map<String,Object> query);
    //查询总数
    int queryCount(@Param("query") Map<String,Object> query);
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
    //编辑
    int updateById(User entity);

    boolean removeByIds(List<Integer> ids);
}
