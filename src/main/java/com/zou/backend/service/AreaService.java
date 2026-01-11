package com.zou.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zou.backend.entity.Area;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 区域服务接口
 * @author OLWH
 */
public interface AreaService extends IService<Area> {

    /**
     * 根据父级 ID 查询区域
     * @param parentId 父级 ID
     * @return 区域列表
     */
    List<Area> getAreasByParentId(Integer parentId);

    /**
     * 根据层级查询区域
     * @param level 层级
     * @return 区域列表
     */
    List<Area> getAreasByLevel(Integer level);

    /**
     * 查询所有子区域
     * @param parentId 父级 ID
     * @return 区域列表
     */
    List<Area> getAllChildren(Integer parentId);

    /**
     * 根据地址模糊查询区域
     * @param address 地址关键词
     * @return 区域列表
     */
    List<Area> getAreasByAddressLike(String address);

    // 删除了 getAreaTree() 方法
    // 前端可以通过 getAreasByParentId(null) 获取根节点，再递归查询子节点
}