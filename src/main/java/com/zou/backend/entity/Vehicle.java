package com.zou.backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 车辆实体类
 *
 * @author OLWH
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("vehicle")
public class Vehicle implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 车辆ID
     */
    @TableId(value = "vehicle_id", type = IdType.AUTO)
    private Integer vehicleId;

    /**
     * 车牌号
     */
    @TableField("plate_number")
    private String plateNumber;

    /**
     * 车辆状态：0-空闲, 1-忙碌
     */
    @TableField("status")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    // 状态枚举常量
    public static class Status {
        public static final int IDLE = 0;    // 空闲
        public static final int BUSY = 1;    // 忙碌
    }
}