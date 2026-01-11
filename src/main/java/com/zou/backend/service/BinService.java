package com.zou.backend.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.zou.backend.entity.Bin;

import java.util.List;
import java.util.Map;

/**
 * 垃圾桶服务接口
 *
 * @author OLWH
 */
public interface BinService extends IService<Bin> {

    /**
     * 根据地区ID查询垃圾桶
     *
     * @param areaId 地区ID
     * @return 垃圾桶列表
     */
    List<Bin> getBinsByAreaId(Integer areaId);

    /**
     * 根据状态查询垃圾桶
     *
     * @param status 状态
     * @return 垃圾桶列表
     */
    List<Bin> getBinsByStatus(Integer status);

    /**
     * 根据类型查询垃圾桶
     *
     * @param type 类型
     * @return 垃圾桶列表
     */
    List<Bin> getBinsByType(Integer type);

    /**
     * 获取溢出垃圾桶
     *
     * @return 溢出垃圾桶列表
     */
    List<Bin> getOverflowBins();

    /**
     * 获取离线垃圾桶
     *
     * @return 离线垃圾桶列表
     */
    List<Bin> getOfflineBins();

    /**
     * 根据位置范围查询垃圾桶
     *
     * @param minLng 最小经度
     * @param maxLng 最大经度
     * @param minLat 最小纬度
     * @param maxLat 最大纬度
     * @return 垃圾桶列表
     */
    List<Bin> getBinsByLocationRange(String minLng, String maxLng, String minLat, String maxLat);

    /**
     * 更新垃圾桶容量
     *
     * @param binId    垃圾桶ID
     * @param capacity 容量
     * @return 更新结果
     */
    boolean updateBinCapacity(Integer binId, Integer capacity);

    /**
     * 批量更新垃圾桶状态
     *
     * @param binIds 垃圾桶ID列表
     * @param status 状态
     * @return 更新结果
     */
    boolean batchUpdateBinStatus(List<Integer> binIds, Integer status);

    /**
     * 获取需要处理的垃圾桶（溢出或容量低的）
     *
     * @param threshold 容量阈值
     * @return 需要处理的垃圾桶列表
     */
    List<Bin> getBinsNeedHandle(Integer threshold);


    /**
     * 更新垃圾桶数据（容量、状态等）
     *
     * @param updateData 包含垃圾桶ID、容量、状态等信息的Map
     * @return 更新结果
     */
    boolean updateBinData(Map<String, Object> updateData);
}