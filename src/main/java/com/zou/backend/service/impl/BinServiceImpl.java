package com.zou.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zou.backend.entity.Bin;
import com.zou.backend.entity.History;
import com.zou.backend.mapper.BinMapper;
import com.zou.backend.service.BinService;
import com.zou.backend.service.HistoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

/**
 * 垃圾桶服务实现类
 *
 * @author OLWH
 */
@Slf4j
@Service
public class BinServiceImpl extends ServiceImpl<BinMapper, Bin> implements BinService {

    @Autowired
    private HistoryService historyService;

    @Override
    public List<Bin> getBinsByAreaId(Integer areaId) {
        QueryWrapper<Bin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("area_id", areaId);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Bin> getBinsByStatus(Integer status) {
        QueryWrapper<Bin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("status", status);
        queryWrapper.orderByDesc("update_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Bin> getBinsByType(Integer type) {
        QueryWrapper<Bin> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", type);
        queryWrapper.orderByDesc("create_time");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public List<Bin> getOverflowBins() {
        return getBinsByStatus(Bin.Status.OVERFLOW);
    }

    @Override
    public List<Bin> getOfflineBins() {
        return getBinsByStatus(Bin.Status.OFFLINE);
    }

    @Override
    public List<Bin> getBinsByLocationRange(String minLng, String maxLng, String minLat, String maxLat) {
        return baseMapper.selectByLocationRange(minLng, maxLng, minLat, maxLat);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateBinCapacity(Integer binId, Integer capacity) {
        int result = baseMapper.updateCapacity(binId, capacity);

        if (result > 0) {
            log.info("更新垃圾桶容量成功：垃圾桶ID={}, 容量={}", binId, capacity);
            return true;
        }

        log.warn("更新垃圾桶容量失败：垃圾桶ID={}", binId);
        return false;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchUpdateBinStatus(List<Integer> binIds, Integer status) {
        if (binIds == null || binIds.isEmpty()) {
            return false;
        }

        int result = baseMapper.updateBatchStatus(binIds, status);

        if (result > 0) {
            log.info("批量更新垃圾桶状态成功：更新{}个垃圾桶", result);
            return true;
        }

        return false;
    }


    @Override
    public List<Bin> getBinsNeedHandle(Integer threshold) {
        QueryWrapper<Bin> queryWrapper = new QueryWrapper<>();
        // 状态为溢出，或者容量低于阈值
        queryWrapper.eq("status", Bin.Status.OVERFLOW)
                .or()
                .lt("capacity", threshold);
        queryWrapper.orderByDesc("status").orderByAsc("capacity");
        return baseMapper.selectList(queryWrapper);
    }

    @Override
    public boolean updateBinData(Map<String, Object> updateData) {
        try {
            //1, 验证数据
            if (updateData == null || updateData.isEmpty()) {
                log.warn("数据为空");
                return false;
            }
            // 提取数据
            Object binIdObj = updateData.get("bin_id");
            if (binIdObj == null) {
                log.warn("ID 为空");
                return false;
            }
            Integer binId;
            switch (binIdObj) {
                case Integer integer -> binId = integer;
                case String s -> binId = Integer.parseInt(s);
                case Number number -> binId = number.intValue();
                default -> {
                    log.warn("更新垃圾桶数据失败：垃圾桶ID格式错误");
                    return false;
                }
            }
            // 3. 检查垃圾桶是否存在
            Bin existingBin = getById(binId);
            if (existingBin == null) {
                log.warn("更新垃圾桶数据失败：垃圾桶不存在，ID={}", binId);
                return false;
            }
            // 4. 提取并验证其他字段
            Bin binToUpdate = new Bin();
            binToUpdate.setBinId(binId);

            // 更新容量
            Object capacityObj = updateData.get("capacity");
            if (capacityObj != null) {
                int capacity;
                switch (capacityObj) {
                    case Integer i -> capacity = i;
                    case String s -> capacity = Integer.parseInt(s);
                    case Number number -> capacity = number.intValue();
                    default -> {
                        log.warn("更新垃圾桶数据失败：容量格式错误");
                        return false;
                    }
                }

                // 验证容量范围（假设容量在0-100之间）
                if (capacity < 0 || capacity > 100) {
                    log.warn("更新垃圾桶数据失败：容量超出范围，ID={}, 容量={}", binId, capacity);
                    return false;
                }
                binToUpdate.setCapacity(capacity);
            }

            // 更新状态
            Object statusObj = updateData.get("status");
            if (statusObj != null) {
                int status;
                switch (statusObj) {
                    case Integer i -> status = i;
                    case String s -> status = Integer.parseInt(s);
                    case Number number -> status = number.intValue();
                    default -> {
                        log.warn("更新垃圾桶数据失败：状态格式错误");
                        return false;
                    }
                }

                // 验证状态值（0-2）
                if (status < 0 || status > 2) {
                    log.warn("更新垃圾桶数据失败：状态值无效，ID={}, 状态={}", binId, status);
                    return false;
                }
                binToUpdate.setStatus(status);
            }

            // 5. 检查是否有需要更新的字段
            if (binToUpdate.getCapacity() == null && binToUpdate.getStatus() == null) {
                log.warn("更新垃圾桶数据失败：没有可更新的字段，ID={}", binId);
                return false;
            }

            // 6. 执行更新
            boolean success = updateById(binToUpdate);

            if (success) {
                log.info("更新垃圾桶数据成功：垃圾桶ID={}, 容量={}, 状态={}",
                        binId, binToUpdate.getCapacity(), binToUpdate.getStatus());

                // 把数据插入
                History history = new History();
                history.setBinId(binId);
                history.setCapacity(binToUpdate.getCapacity());
                history.setStatus(binToUpdate.getStatus());
                history.setCreateTime(binToUpdate.getCreateTime());

                historyService.updateById(history);

                return true;
            } else {
                log.warn("更新垃圾桶数据失败：数据库更新失败，ID={}", binId);
                return false;
            }

        } catch (NumberFormatException e) {
            log.error("更新垃圾桶数据失败：数字格式转换错误，错误信息：{}", e.getMessage());
            return false;
        } catch (Exception e) {
            log.error("更新垃圾桶数据失败：系统异常，错误信息：{}", e.getMessage(), e);
            return false;

        }
    }
}