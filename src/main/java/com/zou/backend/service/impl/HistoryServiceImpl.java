package com.zou.backend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.zou.backend.entity.History;
import com.zou.backend.mapper.HistoryMapper;
import com.zou.backend.service.HistoryService;
import org.springframework.stereotype.Service;

/**
 * @author OLWH
 */
@Service
public class HistoryServiceImpl extends ServiceImpl<HistoryMapper,History> implements HistoryService {
}
