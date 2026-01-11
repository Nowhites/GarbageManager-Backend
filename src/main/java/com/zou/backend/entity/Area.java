package com.zou.backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * 区域实体类
 * @author OLWH
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("area")
public class Area implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 区域ID
     */
    @TableId(value = "area_id", type = IdType.AUTO)
    private Integer areaId;

    /**
     * 父级区域ID
     */
    @TableField("parent_id")
    private Integer parentId;

    /**
     * 地址
     */
    @TableField("address")
    private String address;

    /**
     * 区域层级：0-市, 1-区, 2-街道
     */
    @TableField("level")
    private Integer level;

    // 区域层级枚举常量
    public static class Level {
        public static final int CITY = 0;        // 市
        public static final int DISTRICT = 1;    // 区
        public static final int STREET = 2;      // 街道
    }
}