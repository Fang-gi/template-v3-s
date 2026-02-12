package com.project.platform.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.project.platform.dto.CurrentUserDTO;
import com.project.platform.dto.RetrievePasswordDTO;
import com.project.platform.dto.UpdatePasswordDTO;
import com.project.platform.entity.User;
import com.project.platform.exception.CustomException;
import com.project.platform.mapper.UserMapper;
import com.project.platform.service.UserService;
import com.project.platform.utils.CurrentUserThreadLocal;
import com.project.platform.vo.PageVO;
import jakarta.annotation.Resource;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
public class UserServicelmpl implements UserService {
    @Resource
    private UserMapper userMapper;

    @Value("${resetPassword}")
    private String resetPassword;

    @Override
    public CurrentUserDTO login(String username, String password) {
        // 1. 查询用户
        User user = userMapper.selectByUsername(username);

        // 2. 修复核心判断逻辑：先判空，再判密码，用正确的逻辑运算符
        if (user == null) {
            // 用户名不存在
            throw new CustomException("用户名或密码错误");
        }
        if (!user.getPassword().equals(password)) {
            // 密码错误（这里统一提示“用户名或密码错误”，避免泄露用户存在性）
            throw new CustomException("用户名或密码错误");
        }

        // 3. 判断用户状态（此时user一定非null，不会空指针）
        if ("禁用".equals(user.getStatus())) {
            throw new CustomException("用户已禁用");
        }

        // 4. 转换为DTO并返回
        CurrentUserDTO currentUserDTO = new CurrentUserDTO();
        BeanUtils.copyProperties(user, currentUserDTO);
        return currentUserDTO;
    }

    @Override
    public void register(JSONObject data) {
        User user = new User();
        user.setUsername(data.getString("username"));
        user.setPassword(data.getString("password"));
        user.setNickname(data.getString("nickname"));
        user.setAvatarUrl(data.getString("avatarUrl"));
        //设置时间
        user.setCreateTime(LocalDateTime.now());
        user.setStatus("启用");
        insert(user);

    }

    @Override
    public void updateCurrentUserInfo(CurrentUserDTO currentUserDTO) {

        User user = userMapper.selectById(currentUserDTO.getId());
        user.setId(currentUserDTO.getId());
        user.setNickname(currentUserDTO.getNickname());
        user.setAvatarUrl(currentUserDTO.getAvatarUrl());
        user.setEmail(currentUserDTO.getEmail());
        user.setTel(currentUserDTO.getTel());
        userMapper.updateById(user);


    }

    @Override
    public void updateCurrentUserPassword(UpdatePasswordDTO updatePassword) {
         //用户侧修改
        User user = userMapper.selectById(CurrentUserThreadLocal.getCurrentUser().getId());
        if(!user.getPassword().equals(updatePassword.getNewPassword())){
            throw new CustomException("旧密码不正确");
        }
        user.setPassword(updatePassword.getNewPassword());
        userMapper.updateById(user);

    }

    @Override
    public void resetPassword(Integer id) {
        //管理侧修改
        User user = userMapper.selectById(id);
         user.setPassword(resetPassword);
         userMapper.updateById(user);

    }
    //忘记密码
    @Override
    public void retrievePassword(RetrievePasswordDTO retrievePasswordDTO) {
        //忘记密码，通过手机号找回
        User user = userMapper.selectByTel(retrievePasswordDTO.getTel());
        if(user ==null){
            throw new CustomException("手机号不存在");
        }
        user.setPassword(retrievePasswordDTO.getPassword());
        userMapper.updateById(user);


    }

    @Override
    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }

    @Override
    public User selectByUsername(String username) {
        return userMapper.selectByUsername(username);
    }
    //新增用户
    @Override
    public void insert(User entity) {

       chack(entity);
       entity.setCreateTime(LocalDateTime.now());
        if (entity.getPassword() == null) {
            entity.setPassword(resetPassword);
        }
       userMapper.insert(entity);

    }
    //编辑
    @Override
    public void updateById(User entity) {
        chack(entity);
        userMapper.updateById(entity);

    }

    @Override
    public void removeByIds(List<Integer> ids) {
        userMapper.removeByIds(ids);
    }
    //
    @Override
    public PageVO<User> page(Map<String, Object> query, Integer pageNum, Integer pageSize) {
        PageVO<User> page = new PageVO<>();
        //获取列表数据
        List<User> list = userMapper.queryPage((pageNum - 1) * pageSize, pageSize, query);
        page.setList(list);
        //获取分页总数
        page.setTotal(userMapper.queryCount(query));
        return page;
    }

    @Override
    public List<User> list() {
        return userMapper.list();
    }
    //判断用户名是否重复
    private void chack(User entity){
        User user = userMapper.selectByUsername(entity.getUsername());
        if (user!=null && user.getId()!=entity.getId()) {
            throw new CustomException("用户名已存在");
        }

    }
}
