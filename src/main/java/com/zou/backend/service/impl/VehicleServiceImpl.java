package com.zou.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zou.backend.entity.Vehicle;
import com.zou.backend.mapper.VehicleMapper;
import com.zou.backend.service.VehicleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 车辆服务实现类
 * @author OLWH
 */
@Slf4j
@Service
public class VehicleServiceImpl extends ServiceImpl<VehicleMapper, Vehicle> implements VehicleService {

    @Override
    public Vehicle getVehicleByPlateNumber(String plateNumber) {
        QueryWrapper<Vehicle> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("plate_number", plateNumber);
        return baseMapper.selectOne(queryWrapper);
    }

    @Override
    public List<Vehicle> getVehiclesByStatus(Integer status) {
        QueryWrapper<Vehicle> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", status);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Vehicle> getIdleVehicles() {
        return getVehiclesByStatus(Vehicle.Status.IDLE);
    }

    @Override
    public List<Vehicle> getBusyVehicles() {
        return getVehiclesByStatus(Vehicle.Status.BUSY);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateVehicleStatus(Integer vehicleId, Integer status) {
        Vehicle vehicle = baseMapper.selectById(vehicleId);
        if (vehicle == null) {
            log.warn("更新车辆状态失败：车辆不存在 - {}", vehicleId);
            return false;
        }

        vehicle.setStatus(status);
        int result = baseMapper.updateById(vehicle);

        if (result > 0) {
            log.info("更新车辆状态成功：车辆ID={}, 状态={}", vehicleId, status);
            return true;
        }

        return false;
    }


}