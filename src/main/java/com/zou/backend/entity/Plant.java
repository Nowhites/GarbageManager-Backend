package com.zou.backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 处理厂实体类
 * @author OLWH
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("plants")
public class Plant implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 处理厂ID
     */
    @TableId(value = "plant_id", type = IdType.AUTO)
    private Integer plantId;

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
     * 处理厂类型
     */
    @TableField("type")
    private Integer type;

    /**
     * 电话号码
     */
    @TableField("phone")
    private String phone;

    /**
     * 地址
     */
    @TableField("address")
    private String address;
}