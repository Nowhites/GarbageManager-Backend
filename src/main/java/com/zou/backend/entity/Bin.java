package com.zou.backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 垃圾桶实体类
 * @author OLWH
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("bin")
public class Bin implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 垃圾桶ID
     */
    @TableId(value = "bin_id", type = IdType.AUTO)
    private Integer binId;

    /**
     * 地区ID
     */
    @TableField("area_id")
    private Integer areaId;

    /**
     * 经度
     */
    @TableField("longitude")
    private String longitude;

    /**
     * 纬度
     */
    @TableField("latitude")
    private String latitude;

    /**
     * 地址
     */
    @TableField("address")
    private String address;

    /**
     * 电话号码
     */
    @TableField("phone")
    private String phone;

    /**
     * 类型：0-可回收垃圾, 1-厨余垃圾, 2-有害垃圾, 3-其他垃圾
     */
    @TableField("type")
    private Integer type;

    /**
     * 状态：0-正常, 1-溢出, 2-离线
     */
    @TableField("status")
    private Integer status;

    /**
     * 剩余容量
     */
    @TableField("capacity")
    private Integer capacity;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField(value = "update_time", fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    // 垃圾桶类型枚举常量
    public static class Type {
        public static final int RECYCLABLE = 0;   // 可回收垃圾
        public static final int KITCHEN = 1;      // 厨余垃圾
        public static final int HARMFUL = 2;      // 有害垃圾
        public static final int OTHER = 3;        // 其他垃圾
    }

    // 垃圾桶状态枚举常量
    public static class Status {
        public static final int NORMAL = 0;       // 正常
        public static final int OVERFLOW = 1;     // 溢出
        public static final int OFFLINE = 2;      // 离线
    }
}