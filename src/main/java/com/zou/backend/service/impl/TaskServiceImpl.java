package com.zou.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zou.backend.entity.Task;
import com.zou.backend.entity.Vehicle;
import com.zou.backend.mapper.TaskMapper;
import com.zou.backend.service.TaskService;
import com.zou.backend.service.VehicleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 任务服务实现类
 *
 * @author OLWH
 */
@Slf4j
@Service
public class TaskServiceImpl extends ServiceImpl<TaskMapper, Task> implements TaskService {

    private final VehicleService vehicleService;

    public TaskServiceImpl(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @Override
    public List<Task> getTasksByUserId(Integer userId) {
        QueryWrapper<Task> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("user_id", userId);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Task> getTasksByVehicleId(Integer vehicleId) {
        QueryWrapper<Task> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("vehicle_id", vehicleId);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Task> getTasksByStatus(Integer status) {
        QueryWrapper<Task> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", status);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Task> getTasksByTimeRange(LocalDateTime startTime, LocalDateTime endTime) {
        return baseMapper.selectByTimeRange(startTime, endTime);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean createTask(Task task) {
        // 验证相关数据
        if (task.getUserId() == null || task.getVehicleId() == null ||
                task.getBinId() == null || task.getPlantId() == null) {
            log.warn("创建任务失败：必要参数缺失");
            return false;
        }

        // 设置默认状态
        if (task.getStatus() == null) {
            task.setStatus(Task.Status.PENDING);
        }

        // 更新车辆状态为忙碌
        Vehicle vehicle = vehicleService.getById(task.getVehicleId());
        if (vehicle != null) {
            vehicle.setStatus(Vehicle.Status.BUSY);
            vehicleService.updateById(vehicle);
        }

        // 插入任务
        int result = baseMapper.insert(task);

        if (result > 0) {
            log.info("创建任务成功：任务ID={}", task.getTaskId());
            return true;
        }

        log.error("创建任务失败：数据库插入失败");
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean startTask(Integer taskId) {
        Task task = baseMapper.selectById(taskId);
        if (task == null) {
            log.warn("开始任务失败：任务不存在 - {}", taskId);
            return false;
        }

        // 检查任务状态
        if (!(Task.Status.PENDING == task.getStatus())) {
            log.warn("开始任务失败：任务状态不是未开始 - {}", taskId);
            return false;
        }

        // 更新任务状态和开始时间
        task.setStatus(Task.Status.IN_PROGRESS);
        task.setStartTime(LocalDateTime.now());

        int result = baseMapper.updateById(task);

        if (result > 0) {
            log.info("开始任务成功：任务ID={}", taskId);
            return true;
        }

        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean finishTask(Integer taskId) {
        Task task = baseMapper.selectById(taskId);
        if (task == null) {
            log.warn("完成任务失败：任务不存在 - {}", taskId);
            return false;
        }

        // 检查任务状态
        if (!(Task.Status.IN_PROGRESS == task.getStatus())) {
            log.warn("完成任务失败：任务状态不是进行中 - {}", taskId);
            return false;
        }

        // 更新任务状态和完成时间
        task.setStatus(Task.Status.COMPLETED);
        task.setFinishTime(LocalDateTime.now());

        // 更新车辆状态为空闲
        Vehicle vehicle = vehicleService.getById(task.getVehicleId());
        if (vehicle != null) {
            vehicle.setStatus(Vehicle.Status.IDLE);
            vehicleService.updateById(vehicle);
        }

        int result = baseMapper.updateById(task);

        if (result > 0) {
            log.info("完成任务成功：任务ID={}", taskId);
            return true;
        }

        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean cancelTask(Integer taskId) {
        Task task = baseMapper.selectById(taskId);
        if (task == null) {
            log.warn("取消任务失败：任务不存在 - {}", taskId);
            return false;
        }

        // 只有未开始或进行中的任务可以取消
        if (task.getStatus() != Task.Status.PENDING &&
                task.getStatus() != Task.Status.IN_PROGRESS) {
            log.warn("取消任务失败：任务状态不允许取消 - {}", taskId);
            return false;
        }

        // 更新车辆状态为空闲（如果任务已开始）
        if (Task.Status.IN_PROGRESS == task.getStatus()) {
            Vehicle vehicle = vehicleService.getById(task.getVehicleId());
            if (vehicle != null) {
                vehicle.setStatus(Vehicle.Status.IDLE);
                vehicleService.updateById(vehicle);
            }
        }

        // 删除任务
        int result = baseMapper.deleteById(taskId);

        if (result > 0) {
            log.info("取消任务成功：任务ID={}", taskId);
            return true;
        }

        log.error("取消任务失败：数据库操作失败 - {}", taskId);
        return false;
    }

    @Override
    public List<Task> getTasksByConditions(Integer userId, Integer vehicleId, Integer status) {
        return baseMapper.selectByConditions(userId, vehicleId, status);
    }
}