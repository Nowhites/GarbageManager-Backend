package com.zou.backend.controller;

import com.zou.backend.utils.Result;
import com.zou.backend.entity.User;
import com.zou.backend.service.UserService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 认证控制器 - 处理登录、注册、登出等认证相关操作
 *
 * @author OLWH
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<Map<String,Object>> login(@RequestBody User user, HttpSession session) {
        log.info("用户登录请求: {}", user.getUserName());

        // 调用Service进行登录验证
        User loginUser = userService.login(user.getUserName(), user.getPassword());

        if (loginUser == null) {
            log.warn("登录失败: {}", user.getUserName());
            return Result.fail("用户名或密码错误");
        }

        // 将用户信息存入session
        session.setAttribute("user", loginUser);

        // 返回用户信息（不包含密码）
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("userId", loginUser.getUserId());
        userInfo.put("userName", loginUser.getUserName());
        userInfo.put("role", loginUser.getRole());
        userInfo.put("phone", loginUser.getPhone());

        log.info("用户登录成功: {}", user.getUserName());
        return Result.success("登录成功", userInfo);
    }

    /**
     * 用户注册
     */
    @PostMapping("/register")
    public Result register(@RequestBody User user) {
        log.info("用户注册请求: {}", user.getUserName());

        // 调用Service进行注册
        boolean success = userService.register(user);

        if (success) {
            log.info("用户注册成功: {}", user.getUserName());
            return Result.success("注册成功");
        } else {
            log.warn("用户注册失败: {}", user.getUserName());
            return Result.fail("注册失败，用户名可能已存在");
        }
    }

    /**
     * 用户登出
     */
    @PostMapping("/logout")
    public Result logout(HttpSession session) {
        session.invalidate();
        log.info("用户登出");
        return Result.success("登出成功");
    }

    /**
     * 获取当前用户信息
     */
    @GetMapping("/current")
    public Result<Map<String,Object>> getCurrentUser(HttpSession session) {
        User user = (User) session.getAttribute("user");

        if (user == null) {
            return Result.fail("用户未登录");
        }

        // 重新从数据库获取最新用户信息
        User currentUser = userService.getById(user.getUserId());

        if (currentUser == null) {
            return Result.fail("用户不存在");
        }

        // 返回用户信息（不包含密码）
        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("userId", currentUser.getUserId());
        userInfo.put("userName", currentUser.getUserName());
        userInfo.put("role", currentUser.getRole());
        userInfo.put("phone", currentUser.getPhone());
        userInfo.put("createTime", currentUser.getCreateTime());

        return Result.success("获取成功", userInfo);
    }




}