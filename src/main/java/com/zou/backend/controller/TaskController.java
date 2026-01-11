package com.zou.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zou.backend.entity.Task;
import com.zou.backend.service.TaskService;
import com.zou.backend.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 任务管理控制器
 *
 * @author OLWH
 */
@Slf4j
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * 获取所有任务
     */
    @GetMapping
    public Result<List<Task>> getAllTasks() {
        List<Task> tasks = taskService.list();
        return Result.success("获取成功", tasks);
    }

    /**
     * 分页查询任务
     */
    @GetMapping("/page")
    public Result<Page<Task>> getTasksByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false) Integer vehicleId,
            @RequestParam(required = false) Integer status) {

        Page<Task> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Task> queryWrapper = new QueryWrapper<>();

        if (userId != null) {
            queryWrapper.eq("user_id", userId);
        }

        if (vehicleId != null) {
            queryWrapper.eq("vehicle_id", vehicleId);
        }

        if (status != null) {
            queryWrapper.eq("status", status);
        }

        queryWrapper.orderByDesc("create_time");

        Page<Task> result = taskService.page(page, queryWrapper);
        return Result.success("查询成功", result);
    }

    /**
     * 根据ID获取任务
     */
    @GetMapping("/{id}")
    public Result<Task> getTaskById(@PathVariable Integer id) {
        Task task = taskService.getById(id);
        if (task == null) {
            return Result.fail("任务不存在");
        }
        return Result.success("获取成功", task);
    }

    /**
     * 创建任务
     */
    @PostMapping
    public Result<Task> createTask(@RequestBody Task task) {
        boolean success = taskService.createTask(task);
        if (success) {
            log.info("创建任务成功: {}", task.getTaskId());
            return Result.success("创建成功", task);
        } else {
            log.error("创建任务失败");
            return Result.fail("创建失败");
        }
    }

    /**
     * 更新任务
     */
    @PutMapping("/{id}")
    public Result<Task> updateTask(@PathVariable Integer id, @RequestBody Task task) {
        task.setTaskId(id);
        boolean success = taskService.updateById(task);
        if (success) {
            log.info("更新任务成功: {}", id);
            return Result.success("更新成功");
        } else {
            log.error("更新任务失败: {}", id);
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除任务
     */
    @DeleteMapping("/{id}")
    public Result<Task> deleteTask(@PathVariable Integer id) {
        boolean success = taskService.removeById(id);
        if (success) {
            log.info("删除任务成功: {}", id);
            return Result.success("删除成功");
        } else {
            log.error("删除任务失败: {}", id);
            return Result.fail("删除失败");
        }
    }

    /**
     * 根据用户ID查询任务
     */
    @GetMapping("/user/{userId}")
    public Result<List<Task>> getTasksByUserId(@PathVariable Integer userId) {
        List<Task> tasks = taskService.getTasksByUserId(userId);
        return Result.success("查询成功", tasks);
    }

    /**
     * 根据车辆ID查询任务
     */
    @GetMapping("/vehicle/{vehicleId}")
    public Result<List<Task>> getTasksByVehicleId(@PathVariable Integer vehicleId) {
        List<Task> tasks = taskService.getTasksByVehicleId(vehicleId);
        return Result.success("查询成功", tasks);
    }

    /**
     * 根据状态查询任务
     */
    @GetMapping("/status/{status}")
    public Result<List<Task>> getTasksByStatus(@PathVariable Integer status) {
        List<Task> tasks = taskService.getTasksByStatus(status);
        return Result.success("查询成功", tasks);
    }

    /**
     * 开始任务
     */
    @PutMapping("/{id}/start")
    public Result<Task> startTask(@PathVariable Integer id) {
        boolean success = taskService.startTask(id);
        if (success) {
            log.info("开始任务成功: {}", id);
            return Result.success("任务已开始");
        } else {
            log.error("开始任务失败: {}", id);
            return Result.fail("开始任务失败");
        }
    }

    /**
     * 完成任务
     */
    @PutMapping("/{id}/finish")
    public Result<Task> finishTask(@PathVariable Integer id) {
        boolean success = taskService.finishTask(id);
        if (success) {
            log.info("完成任务成功: {}", id);
            return Result.success("任务已完成");
        } else {
            log.error("完成任务失败: {}", id);
            return Result.fail("完成任务失败");
        }
    }

    /**
     * 取消任务
     */
    @PutMapping("/{id}/cancel")
    public Result<Task> cancelTask(@PathVariable Integer id) {
        boolean success = taskService.cancelTask(id);
        if (success) {
            log.info("取消任务成功: {}", id);
            return Result.success("任务已取消");
        } else {
            log.error("取消任务失败: {}", id);
            return Result.fail("取消任务失败");
        }
    }

    /**
     * 查询指定时间范围内的任务
     */
    @GetMapping("/time-range")
    public Result<List<Task>> getTasksByTimeRange(
            @RequestParam String startTime,
            @RequestParam String endTime) {

        LocalDateTime start = LocalDateTime.parse(startTime);
        LocalDateTime end = LocalDateTime.parse(endTime);

        List<Task> tasks = taskService.getTasksByTimeRange(start, end);
        return Result.success("查询成功", tasks);
    }

    /**
     * 根据多个条件查询任务
     */
    @GetMapping("/conditions")
    public Result<List<Task>> getTasksByConditions(
            @RequestParam(required = false) Integer userId,
            @RequestParam(required = false) Integer vehicleId,
            @RequestParam(required = false) Integer status) {

        List<Task> tasks = taskService.getTasksByConditions(userId, vehicleId, status);
        return Result.success("查询成功", tasks);
    }
}