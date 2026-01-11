package com.zou.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zou.backend.utils.Result;
import com.zou.backend.entity.User;
import com.zou.backend.service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户管理控制器
 *
 * @author OLWH
 */
@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 获取所有用户
     */
    @GetMapping
    public Result<List<User>> getAllUsers() {
        List<User> users = userService.list();
        return Result.success("获取成功", users);
    }

    /**
     * 分页查询用户
     */
    @GetMapping("/page")
    public Result<Page<User>> getUsersByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String userName,
            @RequestParam(required = false) Integer role) {

        Page<User> page = new Page<>(pageNum, pageSize);
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();

        if (userName != null && !userName.trim().isEmpty()) {
            queryWrapper.like("user_name", userName);
        }

        if (role != null) {
            queryWrapper.eq("role", role);
        }

        queryWrapper.orderByDesc("create_time");

        Page<User> result = userService.page(page, queryWrapper);
        return Result.success("查询成功", result);
    }

    /**
     * 根据ID获取用户
     */
    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable Integer id) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.fail("用户不存在");
        }
        return Result.success("获取成功", user);
    }

    /**
     * 创建用户
     */
    @PostMapping
    public Result<User> createUser(@Valid @RequestBody User user) {
        boolean success = userService.save(user);
        if (success) {
            log.info("创建用户成功: {}", user.getUserName());
            return Result.success("创建成功", user);
        } else {
            log.error("创建用户失败: {}", user.getUserName());
            return Result.fail("创建失败");
        }
    }

    /**
     * 更新用户
     */
    @PutMapping("/{id}")
    public Result<User> updateUser(@PathVariable Integer id, @RequestBody User user) {
        user.setUserId(id);
        boolean success = userService.updateById(user);
        if (success) {
            log.info("更新用户成功: {}", id);
            return Result.success("更新成功");
        } else {
            log.error("更新用户失败: {}", id);
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除用户
     */
    @DeleteMapping("/{id}")
    public Result<User> deleteUser(@PathVariable Integer id) {
        boolean success = userService.removeById(id);
        if (success) {
            log.info("删除用户成功: {}", id);
            return Result.success("删除成功");
        } else {
            log.error("删除用户失败: {}", id);
            return Result.fail("删除失败");
        }
    }

    /**
     * 批量删除用户
     */
    @DeleteMapping("/batch")
    public Result<List<User>> batchDeleteUsers(@RequestBody List<Integer> ids) {
        boolean success = userService.batchDeleteUsers(ids);
        if (success) {
            log.info("批量删除用户成功: {}", ids);
            return Result.success("批量删除成功");
        } else {
            log.error("批量删除用户失败: {}", ids);
            return Result.fail("批量删除失败");
        }
    }

    /**
     * 根据角色查询用户
     */
    @GetMapping("/role/{role}")
    public Result<List<User>> getUsersByRole(@PathVariable Integer role) {
        List<User> users = userService.getUsersByRole(role);
        return Result.success("查询成功", users);
    }

    /**
     * 修改密码
     */
    @PutMapping("/{id}/password")
    public Result<User> updatePassword(
            @PathVariable Integer id,
            @RequestParam String oldPassword,
            @RequestParam String newPassword) {

        boolean success = userService.updatePassword(id, oldPassword, newPassword);
        if (success) {
            log.info("修改密码成功: {}", id);
            return Result.success("修改密码成功");
        } else {
            log.error("修改密码失败: {}", id);
            return Result.fail("修改密码失败");
        }
    }
}