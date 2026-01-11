package com.zou.backend.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;

/**
 * 垃圾桶历史状态记录实体类
 *
 * @author OLWH
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Accessors(chain = true)
@TableName("history")
public class History {

    /**
     * 历史记录主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 关联垃圾桶ID
     */
    @TableField("bin_id")
    private Integer binId;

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
     * 记录创建时间
     */
    @TableField(value = "create_time", fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}