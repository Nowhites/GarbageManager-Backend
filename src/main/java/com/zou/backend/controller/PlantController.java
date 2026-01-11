package com.zou.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zou.backend.utils.Result;
import com.zou.backend.entity.Plant;
import com.zou.backend.service.PlantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 处理厂管理控制器
 *
 * @author OLWH
 */
@Slf4j
@RestController
@RequestMapping("/api/plants")
public class PlantController {

    private final PlantService plantService;

    public PlantController(PlantService plantService) {
        this.plantService = plantService;
    }

    /**
     * 获取所有处理厂
     */
    @GetMapping
    public Result<List<Plant>> getAllPlants() {
        List<Plant> plants = plantService.list();
        return Result.success("获取成功", plants);
    }

    /**
     * 分页查询处理厂
     */
    @GetMapping("/page")
    public Result<Page<Plant>> getPlantsByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer type,
            @RequestParam(required = false) String address) {

        Page<Plant> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Plant> queryWrapper = new QueryWrapper<>();

        if (type != null) {
            queryWrapper.eq("type", type);
        }

        if (address != null && !address.trim().isEmpty()) {
            queryWrapper.like("address", address);
        }

        Page<Plant> result = plantService.page(page, queryWrapper);
        return Result.success("查询成功", result);
    }

    /**
     * 根据ID获取处理厂
     */
    @GetMapping("/{id}")
    public Result<Plant> getPlantById(@PathVariable Integer id) {
        Plant plant = plantService.getById(id);
        if (plant == null) {
            return Result.fail("处理厂不存在");
        }
        return Result.success("获取成功", plant);
    }

    /**
     * 创建处理厂
     */
    @PostMapping
    public Result<Plant> createPlant(@RequestBody Plant plant) {
        boolean success = plantService.save(plant);
        if (success) {
            log.info("创建处理厂成功: {}", plant.getPlantId());
            return Result.success("创建成功", plant);
        } else {
            log.error("创建处理厂失败: {}", plant.getPlantId());
            return Result.fail("创建失败");
        }
    }

    /**
     * 更新处理厂
     */
    @PutMapping("/{id}")
    public Result<Plant> updatePlant(@PathVariable Integer id, @RequestBody Plant plant) {
        plant.setPlantId(id);
        boolean success = plantService.updateById(plant);
        if (success) {
            log.info("更新处理厂成功: {}", id);
            return Result.success("更新成功");
        } else {
            log.error("更新处理厂失败: {}", id);
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除处理厂
     */
    @DeleteMapping("/{id}")
    public Result<Plant> deletePlant(@PathVariable Integer id) {
        boolean success = plantService.removeById(id);
        if (success) {
            log.info("删除处理厂成功: {}", id);
            return Result.success("删除成功");
        } else {
            log.error("删除处理厂失败: {}", id);
            return Result.fail("删除失败");
        }
    }

    /**
     * 根据类型查询处理厂
     */
    @GetMapping("/type/{type}")
    public Result<List<Plant>> getPlantsByType(@PathVariable Integer type) {
        List<Plant> plants = plantService.getPlantsByType(type);
        return Result.success("查询成功", plants);
    }

    /**
     * 根据地址模糊查询处理厂
     */
    @GetMapping("/search")
    public Result<List<Plant>> getPlantsByAddressLike(@RequestParam String address) {
        List<Plant> plants = plantService.getPlantsByAddressLike(address);
        return Result.success("查询成功", plants);
    }

    /**
     * 获取最近的处理厂
     */
    @GetMapping("/nearest")
    public Result<Plant> getNearestPlant(
            @RequestParam String longitude,
            @RequestParam String latitude,
            @RequestParam(required = false) Integer type) {

        Plant plant = plantService.getNearestPlant(longitude, latitude, type);
        if (plant == null) {
            return Result.fail("未找到符合条件的处理厂");
        }
        return Result.success("查询成功", plant);
    }
}