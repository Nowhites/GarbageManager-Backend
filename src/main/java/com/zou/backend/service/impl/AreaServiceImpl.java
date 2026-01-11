package com.zou.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zou.backend.entity.Area;
import com.zou.backend.mapper.AreaMapper;
import com.zou.backend.service.AreaService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 区域服务实现类
 * @author OLWH
 */
@Slf4j
@Service
public class AreaServiceImpl extends ServiceImpl<AreaMapper, Area> implements AreaService {

    @Override
    public List<Area> getAreasByParentId(Integer parentId) {
        QueryWrapper<Area> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("parent_id", parentId);
        queryWrapper.orderByAsc("area_id");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Area> getAreasByLevel(Integer level) {
        QueryWrapper<Area> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("level", level);
        queryWrapper.orderByAsc("area_id");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Area> getAllChildren(Integer parentId) {
        return baseMapper.selectAllChildren(parentId);
    }

    @Override
    public List<Area> getAreasByAddressLike(String address) {
        QueryWrapper<Area> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("address", address);
        return baseMapper.selectList(queryWrapper);
    }
}