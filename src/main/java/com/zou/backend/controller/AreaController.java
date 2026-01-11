package com.zou.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.zou.backend.entity.Area;
import com.zou.backend.service.AreaService;
import com.zou.backend.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 区域管理控制器
 *
 * @author OLWH
 */
@Slf4j
@RestController
@RequestMapping("/api/areas")
public class AreaController {

    private final AreaService areaService;

    public AreaController(AreaService areaService) {
        this.areaService = areaService;
    }

    /**
     * 获取所有区域
     */
    @GetMapping
    public Result<List<Area>> getAllAreas() {
        List<Area> areas = areaService.list();
        return Result.success("获取成功", areas);
    }

    /**
     * 分页查询区域
     */
    @GetMapping("/page")
    public Result<Page<Area>> getAreasByPage(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Integer parentId,
            @RequestParam(required = false) Integer level,
            @RequestParam(required = false) String address) {

        Page<Area> page = new Page<>(pageNum, pageSize);
        QueryWrapper<Area> queryWrapper = new QueryWrapper<>();

        if (parentId != null) {
            queryWrapper.eq("parent_id", parentId);
        }

        if (level != null) {
            queryWrapper.eq("level", level);
        }

        if (address != null && !address.trim().isEmpty()) {
            queryWrapper.like("address", address);
        }

        queryWrapper.orderByAsc("area_id");

        Page<Area> result = areaService.page(page, queryWrapper);
        return Result.success("查询成功", result);
    }

    /**
     * 根据ID获取区域
     */
    @GetMapping("/{id}")
    public Result<Area> getAreaById(@PathVariable Integer id) {
        Area area = areaService.getById(id);
        if (area == null) {
            return Result.fail("区域不存在");
        }
        return Result.success("获取成功", area);
    }

    /**
     * 创建区域
     */
    @PostMapping
    public Result<Area> createArea(@RequestBody Area area) {
        boolean success = areaService.save(area);
        if (success) {
            log.info("创建区域成功: {}", area.getAreaId());
            return Result.success("创建成功", area);
        } else {
            log.error("创建区域失败: {}", area.getAreaId());
            return Result.fail("创建失败");
        }
    }

    /**
     * 更新区域
     */
    @PutMapping("/{id}")
    public Result<Area> updateArea(@PathVariable Integer id, @RequestBody Area area) {
        area.setAreaId(id);
        boolean success = areaService.updateById(area);
        if (success) {
            log.info("更新区域成功: {}", id);
            return Result.success("更新成功");
        } else {
            log.error("更新区域失败: {}", id);
            return Result.fail("更新失败");
        }
    }

    /**
     * 删除区域
     */
    @DeleteMapping("/{id}")
    public Result<Area> deleteArea(@PathVariable Integer id) {
        boolean success = areaService.removeById(id);
        if (success) {
            log.info("删除区域成功: {}", id);
            return Result.success("删除成功");
        } else {
            log.error("删除区域失败: {}", id);
            return Result.fail("删除失败");
        }
    }

    /**
     * 根据父级ID查询区域
     */
    @GetMapping("/parent/{parentId}")
    public Result<List<Area>> getAreasByParentId(@PathVariable Integer parentId) {
        List<Area> areas = areaService.getAreasByParentId(parentId);
        return Result.success("查询成功", areas);
    }

    /**
     * 根据层级查询区域
     */
    @GetMapping("/level/{level}")
    public Result<List<Area>> getAreasByLevel(@PathVariable Integer level) {
        List<Area> areas = areaService.getAreasByLevel(level);
        return Result.success("查询成功", areas);
    }

    /**
     * 查询所有子区域
     */
    @GetMapping("/{id}/children")
    public Result<List<Area>> getAllChildren(@PathVariable Integer id) {
        List<Area> areas = areaService.getAllChildren(id);
        return Result.success("查询成功", areas);
    }

    /**
     * 根据地址模糊查询区域
     */
    @GetMapping("/search")
    public Result<List<Area>> getAreasByAddressLike(@RequestParam String address) {
        List<Area> areas = areaService.getAreasByAddressLike(address);
        return Result.success("查询成功", areas);
    }
}