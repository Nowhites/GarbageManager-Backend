package com.zou.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zou.backend.entity.Plant;
import java.util.List;

/**
 * 处理厂服务接口
 * @author OLWH
 */
public interface PlantService extends IService<Plant> {

    /**
     * 根据类型查询处理厂
     * @param type 类型
     * @return 处理厂列表
     */
    List<Plant> getPlantsByType(Integer type);

    /**
     * 根据地址模糊查询处理厂
     * @param address 地址关键词
     * @return 处理厂列表
     */
    List<Plant> getPlantsByAddressLike(String address);

    /**
     * 获取最近的处理厂（根据经纬度）
     * @param longitude 经度
     * @param latitude 纬度
     * @param type 类型（可选）
     * @return 最近的处理厂
     */
    Plant getNearestPlant(String longitude, String latitude, Integer type);
}