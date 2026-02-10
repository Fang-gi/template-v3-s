package com.project.platform.controller;

import com.project.platform.entity.User;
import com.project.platform.service.UserService;
import com.project.platform.vo.PageVO;
import com.project.platform.vo.ResponseVO;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("user")
public class UserController {
    @Resource
    private UserService userService;
    @GetMapping("page")
    public ResponseVO<PageVO<User>> page(
            @RequestParam Map<String,Object> query,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ){
        PageVO<User> page = userService.page(query, pageNum, pageSize);
        return ResponseVO.ok(page );
    }

    @GetMapping("list")
    public ResponseVO<List<User>> list() {
        return ResponseVO.ok(userService.list());

    }
    @GetMapping("selectById/{id}")
    public ResponseVO<User> selectById(@PathVariable("id") Integer id){
        return ResponseVO.ok(userService.selectById(id));
    }

    @GetMapping("selectByUsername/{Username}")
    public ResponseVO<User> selectByUsername(@PathVariable("username") String username){
        return ResponseVO.ok(userService.selectByUsername(username));
    }
    //新增用户
    @PostMapping("add")
    public ResponseVO add(@RequestBody User entity){
        userService.insert(entity);
        return ResponseVO.ok();

    }
    //更新用户
    @PutMapping("update")
    public  ResponseVO update(@RequestBody User entity){
        userService.updateById(entity);
        return ResponseVO.ok();
    }
    //删除
    @DeleteMapping("delBatch")
    public ResponseVO deLBatch(@RequestBody List<Integer> ids){
        userService.removeByIds(ids);
        return ResponseVO.ok();
    }

}
