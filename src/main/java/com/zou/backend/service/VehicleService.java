package com.zou.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zou.backend.entity.Vehicle;
import java.util.List;

/**
 * 车辆服务接口
 * @author OLWH
 */
public interface VehicleService extends IService<Vehicle> {

    /**
     * 根据车牌号查询车辆
     * @param plateNumber 车牌号
     * @return 车辆对象
     */
    Vehicle getVehicleByPlateNumber(String plateNumber);

    /**
     * 根据状态查询车辆
     * @param status 状态
     * @return 车辆列表
     */
    List<Vehicle> getVehiclesByStatus(Integer status);

    /**
     * 获取空闲车辆
     * @return 空闲车辆列表
     */
    List<Vehicle> getIdleVehicles();

    /**
     * 获取忙碌车辆
     * @return 忙碌车辆列表
     */
    List<Vehicle> getBusyVehicles();

    /**
     * 更新车辆状态
     * @param vehicleId 车辆 ID
     * @param status 状态
     * @return 更新结果
     */
    boolean updateVehicleStatus(Integer vehicleId, Integer status);


}