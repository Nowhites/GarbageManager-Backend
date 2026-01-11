// VehicleMapper.java
package com.zou.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.zou.backend.entity.Vehicle;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 车辆表 Mapper 接口
 *
 * @author OLWH
 */
@Mapper
public interface VehicleMapper extends BaseMapper<Vehicle> {
    /**
     * 根据车牌号查询车辆
     *
     * @param plateNumber 车牌号
     * @return 车辆对象
     */
    @Select("SELECT * FROM vehicle WHERE plate_number = #{plateNumber}")
    Vehicle selectByPlateNumber(String plateNumber);

    /**
     * 根据状态查询车辆
     *
     * @param status 状态
     * @return 车辆列表
     */
    @Select("SELECT * FROM vehicle WHERE status = #{status}")
    List<Vehicle> selectByStatus(Integer status);

}