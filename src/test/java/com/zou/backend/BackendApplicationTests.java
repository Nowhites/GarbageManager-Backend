package com.zou.backend;

import com.zou.backend.entity.User;
import com.zou.backend.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 测试UserMapper：通过ID=1查询用户
 */
@SpringBootTest
class BackendApplicationTests {

    // 自动注入UserMapper（已标注@Mapper，Spring可扫描到）
    @Autowired
    private UserMapper userMapper;

    /**
     * 核心测试方法：查询ID为1的用户，验证Mapper功能是否正常
     */
    @Test
    void testUserMapperSelectById() {
        // 定义要查询的用户ID（固定为1）
        Integer targetUserId = 1;

        System.out.println("=== 开始查询ID为【" + targetUserId + "】的用户 ===");

        // 调用MyBatis-Plus BaseMapper内置的selectById方法（无需自定义SQL，直接使用）
        User user = userMapper.selectById(targetUserId);

        // 处理查询结果，打印详细信息
        if (user != null) {
            System.out.println("=== 查询成功，用户详情如下 ===");
            System.out.println("用户ID：" + user.getUserId());
            System.out.println("用户名：" + user.getUserName());
            System.out.println("用户密码：" + user.getPassword()); // 实际项目中建议隐藏密码，测试环境可展示
            System.out.println("用户角色：" + getRoleDesc(user.getRole()));
            System.out.println("手机号码：" + user.getPhone());
            System.out.println("创建时间：" + (user.getCreateTime() != null ? user.getCreateTime() : "未设置"));
        } else {
            System.out.println("=== 查询失败：未找到ID为【" + targetUserId + "】的用户 ===");
            System.out.println("温馨提示：请先确认GarbageManager数据库的user表中是否存在ID=1的记录");
        }
    }

    /**
     * 辅助方法：将角色数字转换为中文描述（复用你之前的逻辑，保持一致性）
     */
    private String getRoleDesc(Integer role) {
        if (role == null) {
            return "未知角色";
        }
        return switch (role) {
            case 0 -> "最高权限admin";
            case 1 -> "管理员manager";
            case 2 -> "工作人员Worker";
            default -> "无效角色";
        };
    }
}
