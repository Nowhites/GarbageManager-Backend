package com.zou.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zou.backend.entity.User;
import com.zou.backend.mapper.UserMapper;
import com.zou.backend.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户服务实现类
 *
 * @author OLWH
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User login(String userName, String password) {
        // 查询用户
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", userName);
        User user = baseMapper.selectOne(queryWrapper);

        // 验证用户是否存在
        if (user == null) {
            log.warn("登录失败：用户名不存在 - {}", userName);
            return null;
        }

        // 验证密码（实际项目中应该使用加密密码）
        if (!user.getPassword().equals(password)) {
            log.warn("登录失败：密码错误 - {}", userName);
            return null;
        }

        log.info("用户登录成功：{}", userName);
        return user;
    }

    @Override
    public boolean register(User user) {
        // 检查用户名是否已存在
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", user.getUserName());
        if (baseMapper.selectCount(queryWrapper) > 0) {
            log.warn("注册失败：用户名已存在 - {}", user.getUserName());
            return false;
        }

        // 检查手机号是否已存在
        if (user.getPhone() != null && !user.getPhone().isEmpty()) {
            queryWrapper.clear();
            queryWrapper.eq("phone", user.getPhone());
            if (baseMapper.selectCount(queryWrapper) > 0) {
                log.warn("注册失败：手机号已存在 - {}", user.getPhone());
                return false;
            }
        }

        // 设置默认角色（如果没有指定）
        if (user.getRole() == null) {
            // 默认注册为工作人员
            user.setRole(User.Role.WORKER);
        }

        // 密码加密（这里简单示例，实际应使用更安全的加密方式）
        // user.setPassword(DigestUtils.md5DigestAsHex(user.getPassword().getBytes()));


        // 插入用户
        int result = baseMapper.insert(user);
        if (result > 0) {
            log.info("用户注册成功：{}", user.getUserName());
            return true;
        }

        log.error("用户注册失败：数据库插入失败 - {}", user.getUserName());
        return false;
    }

    @Override
    public User getUserByUserName(String userName) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_name", userName);
        return baseMapper.selectOne(queryWrapper);
    }

    @Override
    public User getUserByPhone(String phone) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("phone", phone);
        return baseMapper.selectOne(queryWrapper);
    }

    @Override
    public List<User> getUsersByRole(Integer role) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("role", role);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updatePassword(Integer userId, String oldPassword, String newPassword) {
        // 验证用户
        User user = baseMapper.selectById(userId);
        if (user == null) {
            log.warn("修改密码失败：用户不存在 - {}", userId);
            return false;
        }

        // 验证旧密码
        if (!user.getPassword().equals(oldPassword)) {
            log.warn("修改密码失败：旧密码错误 - {}", userId);
            return false;
        }

        // 更新密码
        user.setPassword(newPassword);
        int result = baseMapper.updateById(user);

        if (result > 0) {
            log.info("修改密码成功：{}", userId);
            return true;
        }

        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchDeleteUsers(List<Integer> userIds) {
        if (userIds == null || userIds.isEmpty()) {
            return false;
        }

        // 批量删除
        int result = baseMapper.deleteBatchIds(userIds);

        if (result > 0) {
            log.info("批量删除用户成功：删除{}个用户", result);
            return true;
        }

        return false;
    }
}