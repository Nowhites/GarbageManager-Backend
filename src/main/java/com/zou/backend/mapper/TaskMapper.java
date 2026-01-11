// TaskMapper.java
package com.zou.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zou.backend.entity.Task;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 任务表 Mapper 接口
 *
 * @author OLWH
 */
@Mapper
public interface TaskMapper extends BaseMapper<Task> {
    /**
     * 根据用户ID查询任务
     *
     * @param userId 用户ID
     * @return 任务列表
     */
    @Select("SELECT * FROM task WHERE user_id = #{userId}")
    List<Task> selectByUserId(Integer userId);

    /**
     * 根据车辆ID查询任务
     *
     * @param vehicleId 车辆ID
     * @return 任务列表
     */
    @Select("SELECT * FROM task WHERE vehicle_id = #{vehicleId}")
    List<Task> selectByVehicleId(Integer vehicleId);

    /**
     * 根据状态查询任务
     *
     * @param status 状态
     * @return 任务列表
     */
    @Select("SELECT * FROM task WHERE status = #{status}")
    List<Task> selectByStatus(Integer status);

    /**
     * 查询指定时间范围内的任务
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 任务列表
     */
    @Select("SELECT * FROM task WHERE create_time BETWEEN #{startTime} AND #{endTime}")
    List<Task> selectByTimeRange(@Param("startTime") LocalDateTime startTime,
                                 @Param("endTime") LocalDateTime endTime);

    /**
     * 更新任务状态
     *
     * @param taskId 任务ID
     * @param status 状态
     * @return 更新数量
     */
    @Update("UPDATE task SET status = #{status} WHERE task_id = #{taskId}")
    int updateStatus(@Param("taskId") Integer taskId, @Param("status") Integer status);

    /**
     * 开始任务
     *
     * @param taskId    任务ID
     * @param startTime 开始时间
     * @return 更新数量
     */
    @Update("UPDATE task SET status = '1', start_time = #{startTime} WHERE task_id = #{taskId}")
    int startTask(@Param("taskId") Integer taskId, @Param("startTime") LocalDateTime startTime);

    /**
     * 完成任务
     *
     * @param taskId     任务ID
     * @param finishTime 完成时间
     * @return 更新数量
     */
    @Update("UPDATE task SET status = '2', finish_time = #{finishTime} WHERE task_id = #{taskId}")
    int finishTask(@Param("taskId") Integer taskId, @Param("finishTime") LocalDateTime finishTime);

    /**
     * 根据多个条件查询任务
     *
     * @param userId    用户ID（可选）
     * @param vehicleId 车辆ID（可选）
     * @param status    状态（可选）
     * @return 任务列表
     */
    @Select("SELECT * FROM task " +
            "WHERE (#{userId} IS NULL OR user_id = #{userId}) " +
            "AND (#{vehicleId} IS NULL OR vehicle_id = #{vehicleId}) " +
            "AND (#{status} IS NULL OR status = #{status})")
    List<Task> selectByConditions(@Param("userId") Integer userId,
                                  @Param("vehicleId") Integer vehicleId,
                                  @Param("status") Integer status);
}