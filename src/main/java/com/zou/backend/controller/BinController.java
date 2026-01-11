package com.zou.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zou.backend.entity.Bin;
import com.zou.backend.service.BinService;
import com.zou.backend.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 垃圾桶管理控制器
 *
 * @author OLWH
 */
@Slf4j
@RestController
@RequestMapping("/api/bins")
public class BinController {

    private final BinService binService;

    public BinController(BinService binService) {
        this.binService = binService;
    }

    /**
     * 获取所有垃圾桶
     */
    @GetMapping
    public Result<List<Bin>> getAllBins() {
        List<Bin> bins = binService.list();
        return Result.success("获取成功", bins);
    }

    /**
     * 分页查询垃圾桶
     */
    @GetMapping("/page")
    public Result<Page<Bin>> getBinsByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer areaId,
            @RequestParam(required = false) Integer status,
            @RequestParam(required = false) Integer type) {

        Page<Bin> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Bin> queryWrapper = new QueryWrapper<>();

        if (areaId != null) {
            queryWrapper.eq("area_id", areaId);
        }

        if (status != null) {
            queryWrapper.eq("status", status);
        }

        if (type != null) {
            queryWrapper.eq("type", type);
        }

        queryWrapper.orderByDesc("update_time");

        Page<Bin> result = binService.page(page, queryWrapper);
        return Result.success("查询成功", result);
    }

    /**
     * 根据 ID获取垃圾桶
     */
    @GetMapping("/{id}")
    public Result<Bin> getBinById(@PathVariable Integer id) {
        Bin bin = binService.getById(id);
        if (bin == null) {
            return Result.fail("垃圾桶不存在");
        }
        return Result.success("获取成功", bin);
    }

    /**
     * 创建垃圾桶
     */
    @PostMapping
    public Result<Bin> createBin(@RequestBody Bin bin) {
        boolean success = binService.save(bin);
        if (success) {
            log.info("创建垃圾桶成功: {}", bin.getBinId());
            return Result.success("创建成功", bin);
        } else {
            log.error("创建垃圾桶失败: {}", bin.getBinId());
            return Result.fail("创建失败");
        }
    }

    /**
     * 更新垃圾桶（全量更新）
     */
    @PutMapping("/{id}")
    public Result<Bin> updateBin(@PathVariable Integer id, @RequestBody Bin bin) {
        bin.setBinId(id);
        boolean success = binService.updateById(bin);
        if (success) {
            log.info("更新垃圾桶成功: {}", id);
            return Result.success("更新成功");
        } else {
            log.error("更新垃圾桶失败: {}", id);
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除垃圾桶
     */
    @DeleteMapping("/{id}")
    public Result<Bin> deleteBin(@PathVariable Integer id) {
        boolean success = binService.removeById(id);
        if (success) {
            log.info("删除垃圾桶成功: {}", id);
            return Result.success("删除成功");
        } else {
            log.error("删除垃圾桶失败: {}", id);
            return Result.fail("删除失败");
        }
    }

    /**
     * 根据地区 eID查询垃圾桶
     */
    @GetMapping("/area/{areaId}")
    public Result<List<Bin>> getBinsByAreaId(@PathVariable Integer areaId) {
        List<Bin> bins = binService.getBinsByAreaId(areaId);
        return Result.success("查询成功", bins);
    }

    /**
     * 根据状态查询垃圾桶
     */
    @GetMapping("/status/{status}")
    public Result<List<Bin>> getBinsByStatus(@PathVariable Integer status) {
        List<Bin> bins = binService.getBinsByStatus(status);
        return Result.success("查询成功", bins);
    }

    /**
     * 根据类型查询垃圾桶
     */
    @GetMapping("/type/{type}")
    public Result<List<Bin>> getBinsByType(@PathVariable Integer type) {
        List<Bin> bins = binService.getBinsByType(type);
        return Result.success("查询成功", bins);
    }

    /**
     * 获取溢出垃圾桶
     */
    @GetMapping("/overflow")
    public Result<List<Bin>> getOverflowBins() {
        List<Bin> bins = binService.getOverflowBins();
        return Result.success("查询成功", bins);
    }

    /**
     * 获取离线垃圾桶
     */
    @GetMapping("/offline")
    public Result<List<Bin>> getOfflineBins() {
        List<Bin> bins = binService.getOfflineBins();
        return Result.success("查询成功", bins);
    }

    /**
     * 更新垃圾桶容量（原方法，保持兼容性）
     */
    @PutMapping("/{id}/capacity")
    public Result<Bin> updateBinCapacity(
            @PathVariable Integer id,
            @RequestParam Integer capacity) {

        boolean success = binService.updateBinCapacity(id, capacity);
        if (success) {
            log.info("更新垃圾桶容量成功: 垃圾桶ID={}, 容量={}", id, capacity);
            return Result.success("更新成功");
        } else {
            log.error("更新垃圾桶容量失败: 垃圾桶ID={}", id);
            return Result.fail("更新失败");
        }
    }

    /**
     * 更新垃圾桶数据（新方法，接收JSON格式数据）
     * 请求示例：
     * {
     * "binId": 1,
     * "capacity": 75,
     * "status": 0
     * }
     */
    @PutMapping("/update-data")
    public Result<Bin> updateBinData(@RequestBody Map<String, Object> updateData) {
        boolean success = binService.updateBinData(updateData);

        if (success) {
            log.info("更新垃圾桶数据成功");
            return Result.success("更新成功");
        } else {
            log.error("更新垃圾桶数据失败");
            return Result.fail("更新失败");
        }
    }

    /**
     * 根据位置范围查询垃圾桶
     */
    @GetMapping("/location")
    public Result<List<Bin>> getBinsByLocationRange(
            @RequestParam String minLng,
            @RequestParam String maxLng,
            @RequestParam String minLat,
            @RequestParam String maxLat) {

        List<Bin> bins = binService.getBinsByLocationRange(minLng, maxLng, minLat, maxLat);
        return Result.success("查询成功", bins);
    }

    /**
     * 获取需要处理的垃圾桶
     */
    @GetMapping("/need-handle")
    public Result<List<Bin>> getBinsNeedHandle(
            @RequestParam(defaultValue = "20") Integer threshold) {

        List<Bin> bins = binService.getBinsNeedHandle(threshold);
        return Result.success("查询成功", bins);
    }
}