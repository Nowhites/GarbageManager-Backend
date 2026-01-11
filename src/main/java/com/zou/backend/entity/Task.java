package com.zou.backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 任务实体类
 * @author OLWH
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("task")
public class Task implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 任务ID
     */
    @TableId(value = "task_id", type = IdType.AUTO)
    private Integer taskId;

    /**
     * 关联用户ID
     */
    @TableField("user_id")
    private Integer userId;

    /**
     * 关联车辆ID
     */
    @TableField("vehicle_id")
    private Integer vehicleId;

    /**
     * 关联垃圾桶ID
     */
    @TableField("bin_id")
    private Integer binId;

    /**
     * 关联处理厂ID
     */
    @TableField("plant_id")
    private Integer plantId;

    /**
     * 任务状态：0-未开始, 1-进行中, 2-已完成
     */
    @TableField("status")
    private Integer status;

    /**
     * 创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    /**
     * 开始时间
     */
    @TableField("start_time")
    private LocalDateTime startTime;

    /**
     * 完成时间
     */
    @TableField("finish_time")
    private LocalDateTime finishTime;

    // 任务状态枚举常量
    public static class Status {
        public static final int PENDING = 0;     // 未开始
        public static final int IN_PROGRESS = 1; // 进行中
        public static final int COMPLETED = 2;   // 已完成
    }
}