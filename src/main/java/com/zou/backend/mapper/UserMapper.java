package com.zou.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zou.backend.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

/**
 * 用户表 Mapper 接口
 *
 * @author OLWH
 */
@Mapper
public interface UserMapper extends BaseMapper<User> {
    /**
     * 根据用户名查询用户
     *
     * @param userName 用户名
     * @return 用户对象
     */
    @Select("SELECT * FROM user WHERE user_name = #{userName}")
    User selectByUserName(String userName);

    /**
     * 根据手机号查询用户
     *
     * @param phone 手机号
     * @return 用户对象
     */
    @Select("SELECT * FROM user WHERE phone = #{phone}")
    User selectByPhone(String phone);
}
