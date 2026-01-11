package com.zou.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zou.backend.entity.Task;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 任务服务接口
 *
 * @author OLWH
 */
public interface TaskService extends IService<Task> {

    /**
     * 根据用户ID查询任务
     *
     * @param userId 用户ID
     * @return 任务列表
     */
    List<Task> getTasksByUserId(Integer userId);

    /**
     * 根据车辆ID查询任务
     *
     * @param vehicleId 车辆ID
     * @return 任务列表
     */
    List<Task> getTasksByVehicleId(Integer vehicleId);

    /**
     * 根据状态查询任务
     *
     * @param status 状态
     * @return 任务列表
     */
    List<Task> getTasksByStatus(Integer status);

    /**
     * 查询指定时间范围内的任务
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return 任务列表
     */
    List<Task> getTasksByTimeRange(LocalDateTime startTime, LocalDateTime endTime);

    /**
     * 创建新任务
     *
     * @param task 任务信息
     * @return 创建结果
     */
    boolean createTask(Task task);

    /**
     * 开始任务
     *
     * @param taskId 任务ID
     * @return 开始结果
     */
    boolean startTask(Integer taskId);

    /**
     * 完成任务
     *
     * @param taskId 任务ID
     * @return 完成结果
     */
    boolean finishTask(Integer taskId);

    /**
     * 取消任务
     *
     * @param taskId 任务ID
     * @return 取消结果
     */
    boolean cancelTask(Integer taskId);

    /**
     * 根据多个条件查询任务
     *
     * @param userId    用户ID（可选）
     * @param vehicleId 车辆ID（可选）
     * @param status    状态（可选）
     * @return 任务列表
     */
    List<Task> getTasksByConditions(Integer userId, Integer vehicleId, Integer status);

}