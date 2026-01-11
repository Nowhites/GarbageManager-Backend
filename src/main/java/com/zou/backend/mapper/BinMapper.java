// BinMapper.java
package com.zou.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zou.backend.entity.Bin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

/**
 * 垃圾桶表 Mapper 接口
 *
 * @author OLWH
 */
@Mapper
public interface BinMapper extends BaseMapper<Bin> {
    /**
     * 根据地区ID查询垃圾桶
     *
     * @param areaId 地区ID
     * @return 垃圾桶列表
     */
    @Select("SELECT * FROM bin WHERE area_id = #{areaId}")
    List<Bin> selectByAreaId(Integer areaId);

    /**
     * 根据状态查询垃圾桶
     *
     * @param status 状态
     * @return 垃圾桶列表
     */
    @Select("SELECT * FROM bin WHERE status = #{status}")
    List<Bin> selectByStatus(Integer status);

    /**
     * 根据类型查询垃圾桶
     *
     * @param type 类型
     * @return 垃圾桶列表
     */
    @Select("SELECT * FROM bin WHERE type = #{type}")
    List<Bin> selectByType(Integer type);

    /**
     * 根据位置范围查询垃圾桶
     *
     * @param minLng 最小经度
     * @param maxLng 最大经度
     * @param minLat 最小纬度
     * @param maxLat 最大纬度
     * @return 垃圾桶列表
     */
    @Select("SELECT * FROM bin WHERE longitude >= #{minLng} AND longitude <= #{maxLng} " +
            "AND latitude >= #{minLat} AND latitude <= #{maxLat}")
    List<Bin> selectByLocationRange(@Param("minLng") String minLng,
                                    @Param("maxLng") String maxLng,
                                    @Param("minLat") String minLat,
                                    @Param("maxLat") String maxLat);

    /**
     * 更新垃圾桶容量
     *
     * @param binId    垃圾桶 ID
     * @param capacity 容量
     * @return 更新数量
     */
    @Update("UPDATE bin SET capacity = #{capacity}, update_time = NOW() WHERE bin_id = #{binId}")
    int updateCapacity(@Param("binId") Integer binId, @Param("capacity") Integer capacity);

    /**
     * 批量更新垃圾桶状态
     *
     * @param binIds 垃圾桶ID列表
     * @param status 状态
     * @return 更新数量
     */
    @Update("<script>" +
            "UPDATE bin SET status = #{status}, update_time = NOW() " +
            "WHERE bin_id IN " +
            "<foreach item='id' collection='binIds' open='(' separator=',' close=')'>" +
            "#{id}" +
            "</foreach>" +
            "</script>")
    int updateBatchStatus(@Param("binIds") List<Integer> binIds, @Param("status") Integer status);
}