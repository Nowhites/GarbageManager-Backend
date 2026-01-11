// PlantMapper.java
package com.zou.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zou.backend.entity.Plant;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 处理厂表 Mapper 接口
 *
 * @author OLWH
 */
@Mapper
public interface PlantMapper extends BaseMapper<Plant> {
    /**
     * 根据类型查询处理厂
     *
     * @param type 类型
     * @return 处理厂列表
     */
    @Select("SELECT * FROM plants WHERE type = #{type}")
    List<Plant> selectByType(Integer type);

    /**
     * 根据地址模糊查询处理厂
     *
     * @param address 地址关键词
     * @return 处理厂列表
     */
    @Select("SELECT * FROM plants WHERE address LIKE CONCAT('%', #{address}, '%')")
    List<Plant> selectByAddressLike(String address);
}