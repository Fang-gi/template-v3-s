package com.project.platform.service;

import com.project.platform.entity.User;
import com.project.platform.vo.PageVO;

import java.util.List;
import java.util.Map;

public interface UserService extends CommonService{
    //分页查询
    PageVO<User> page(Map<String,Object> query,Integer pageNum,Integer pageSize);
    //列表返回
    List<User> list();

    //通过ID来查
    User selectById(Integer id);

    //通过username来查
    User selectByUsername(String username);

    //新增
    void insert(User user);

    //编辑
    void updateById(User entity);
    //删除
    void removeByIds(List<Integer> ids);
}
