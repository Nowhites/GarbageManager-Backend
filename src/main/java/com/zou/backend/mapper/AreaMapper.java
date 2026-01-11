package com.zou.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zou.backend.entity.Area;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 区域表 Mapper 接口
 *
 * @author OLWH
 */
@Mapper
public interface AreaMapper extends BaseMapper<Area> {
    /**
     * 根据父级 ID查询区域
     *
     * @param parentId 父级 ID
     * @return 区域列表
     */
    @Select("SELECT * FROM area WHERE parent_id = #{parentId}")
    List<Area> selectByParentId(Integer parentId);

    /**
     * 根据层级查询区域
     *
     * @param level 层级
     * @return 区域列表
     */
    @Select("SELECT * FROM area WHERE level = #{level}")
    List<Area> selectByLevel(Integer level);

    /**
     * 查询所有子区域
     *
     * @param parentId 父级ID
     * @return 区域列表
     */
    @Select("SELECT * FROM area WHERE parent_id = #{parentId}")
    List<Area> selectAllChildren(Integer parentId);

    /**
     * 根据地址模糊查询区域
     *
     * @param address 地址关键词
     * @return 区域列表
     */
    @Select("SELECT * FROM area WHERE address LIKE '%${address}%'")
    List<Area> selectByAddressLike(String address);
}