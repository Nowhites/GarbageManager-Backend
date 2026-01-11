package com.zou.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zou.backend.entity.User;

import java.util.List;

/**
 * 用户服务接口
 *
 * @author OLWH
 */
public interface UserService extends IService<User> {

    /**
     * 用户登录
     *
     * @param userName 用户名
     * @param password 密码
     * @return 用户对象，登录失败返回null
     */
    User login(String userName, String password);

    /**
     * 用户注册
     *
     * @param user 用户信息
     * @return 注册结果
     */
    boolean register(User user);

    /**
     * 根据用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象
     */
    User getUserByUserName(String userName);

    /**
     * 根据手机号查询用户
     *
     * @param phone 手机号
     * @return 用户对象
     */
    User getUserByPhone(String phone);

    /**
     * 根据角色查询用户
     *
     * @param role 角色
     * @return 用户列表
     */
    List<User> getUsersByRole(Integer role);

    /**
     * 更新用户密码
     *
     * @param userId      用户ID
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return 更新结果
     */
    boolean updatePassword(Integer userId, String oldPassword, String newPassword);

    /**
     * 批量删除用户
     *
     * @param userIds 用户ID列表
     * @return 删除结果
     */
    boolean batchDeleteUsers(List<Integer> userIds);
}