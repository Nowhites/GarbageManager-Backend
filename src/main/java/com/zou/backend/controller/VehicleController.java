package com.zou.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zou.backend.utils.Result;
import com.zou.backend.entity.Vehicle;
import com.zou.backend.service.VehicleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 车辆管理控制器
 * @author OLWH
 */
@Slf4j
@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    /**
     * 获取所有车辆
     */
    @GetMapping
    public Result<List<Vehicle>> getAllVehicles() {
        List<Vehicle> vehicles = vehicleService.list();
        return Result.success("获取成功", vehicles);
    }

    /**
     * 分页查询车辆
     */
    @GetMapping("/page")
    public Result<Page<Vehicle>> getVehiclesByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String plateNumber,
            @RequestParam(required = false) Integer status) {

        Page<Vehicle> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Vehicle> queryWrapper = new QueryWrapper<>();

        if (plateNumber != null && !plateNumber.trim().isEmpty()) {
            queryWrapper.like("plate_number", plateNumber);
        }

        if (status != null) {
            queryWrapper.eq("status", status);
        }

        queryWrapper.orderByDesc("create_time");

        Page<Vehicle> result = vehicleService.page(page, queryWrapper);
        return Result.success("查询成功", result);
    }

    /**
     * 根据ID获取车辆
     */
    @GetMapping("/{id}")
    public Result<Vehicle> getVehicleById(@PathVariable Integer id) {
        Vehicle vehicle = vehicleService.getById(id);
        if (vehicle == null) {
            return Result.fail("车辆不存在");
        }
        return Result.success("获取成功", vehicle);
    }

    /**
     * 根据车牌号获取车辆
     */
    @GetMapping("/plate/{plateNumber}")
    public Result<Vehicle> getVehicleByPlateNumber(@PathVariable String plateNumber) {
        Vehicle vehicle = vehicleService.getVehicleByPlateNumber(plateNumber);
        if (vehicle == null) {
            return Result.fail("车辆不存在");
        }
        return Result.success("获取成功", vehicle);
    }

    /**
     * 创建车辆
     */
    @PostMapping
    public Result<Vehicle> createVehicle(@RequestBody Vehicle vehicle) {
        // 检查车牌号是否已存在
        Vehicle existing = vehicleService.getVehicleByPlateNumber(vehicle.getPlateNumber());
        if (existing != null) {
            return Result.fail("车牌号已存在");
        }

        boolean success = vehicleService.save(vehicle);
        if (success) {
            log.info("创建车辆成功: {}", vehicle.getPlateNumber());
            return Result.success("创建成功", vehicle);
        } else {
            log.error("创建车辆失败: {}", vehicle.getPlateNumber());
            return Result.fail("创建失败");
        }
    }

    /**
     * 更新车辆
     */
    @PutMapping("/{id}")
    public Result<Vehicle> updateVehicle(@PathVariable Integer id, @RequestBody Vehicle vehicle) {
        vehicle.setVehicleId(id);
        boolean success = vehicleService.updateById(vehicle);
        if (success) {
            log.info("更新车辆成功: {}", id);
            return Result.success("更新成功");
        } else {
            log.error("更新车辆失败: {}", id);
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除车辆
     */
    @DeleteMapping("/{id}")
    public Result<Vehicle> deleteVehicle(@PathVariable Integer id) {
        boolean success = vehicleService.removeById(id);
        if (success) {
            log.info("删除车辆成功: {}", id);
            return Result.success("删除成功");
        } else {
            log.error("删除车辆失败: {}", id);
            return Result.fail("删除失败");
        }
    }

    /**
     * 根据状态查询车辆
     */
    @GetMapping("/status/{status}")
    public Result<List<Vehicle>> getVehiclesByStatus(@PathVariable Integer status) {
        List<Vehicle> vehicles = vehicleService.getVehiclesByStatus(status);
        return Result.success("查询成功", vehicles);
    }

    /**
     * 获取空闲车辆
     */
    @GetMapping("/idle")
    public Result<List<Vehicle>> getIdleVehicles() {
        List<Vehicle> vehicles = vehicleService.getIdleVehicles();
        return Result.success("查询成功", vehicles);
    }

    /**
     * 获取忙碌车辆
     */
    @GetMapping("/busy")
    public Result<List<Vehicle>> getBusyVehicles() {
        List<Vehicle> vehicles = vehicleService.getBusyVehicles();
        return Result.success("查询成功", vehicles);
    }

    /**
     * 更新车辆状态
     */
    @PutMapping("/{id}/status")
    public Result<Vehicle> updateVehicleStatus(
            @PathVariable Integer id,
            @RequestParam Integer status) {

        boolean success = vehicleService.updateVehicleStatus(id, status);
        if (success) {
            log.info("更新车辆状态成功: 车辆ID={}, 状态={}", id, status);
            return Result.success("更新成功");
        } else {
            log.error("更新车辆状态失败: 车辆ID={}", id);
            return Result.fail("更新失败");
        }
    }
}