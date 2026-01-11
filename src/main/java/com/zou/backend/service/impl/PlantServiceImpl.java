package com.zou.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zou.backend.entity.Plant;
import com.zou.backend.mapper.PlantMapper;
import com.zou.backend.service.PlantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 处理厂服务实现类
 * @author OLWH
 */
@Slf4j
@Service
public class PlantServiceImpl extends ServiceImpl<PlantMapper, Plant> implements PlantService {

    @Override
    public List<Plant> getPlantsByType(Integer type) {
        QueryWrapper<Plant> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", type);
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Plant> getPlantsByAddressLike(String address) {
        QueryWrapper<Plant> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("address", address);
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public Plant getNearestPlant(String longitude, String latitude, Integer type) {
        // 这里实现根据经纬度计算距离的逻辑
        // 由于数据库存储的是字符串，这里简化处理，实际应用中可能需要转换为数值类型

        QueryWrapper<Plant> queryWrapper = new QueryWrapper<>();
        if (type != null) {
            queryWrapper.eq("type", type);
        }

        List<Plant> plants = baseMapper.selectList(queryWrapper);

        if (plants.isEmpty()) {
            return null;
        }

        // 简化处理：返回第一个符合条件的处理厂
        // 实际应用中应该计算距离并返回最近的
        return plants.get(0);
    }
}