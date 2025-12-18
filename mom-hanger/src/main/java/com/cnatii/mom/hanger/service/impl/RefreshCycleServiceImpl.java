package com.cnatii.mom.hanger.service.impl;

import com.cnatii.mom.common.hanger.dto.query.RefreshCycleQueryDto;
import com.cnatii.mom.hanger.biz.RefreshCycleBiz;
import com.cnatii.mom.hanger.entity.RefreshCycle;
import com.cnatii.mom.hanger.service.RefreshCycleService;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 衣架周期检测表 服务实现类
 * </p>
 *
 * @author csy
 * @since 2024-01-15
 */
@Service
public class RefreshCycleServiceImpl implements RefreshCycleService {
    @Resource
    private RefreshCycleBiz refreshCycleBiz;

    /**
     * 查询周期配置数据
     *
     * @return
     */
    @Override
    public RefreshCycle queryByModel(RefreshCycleQueryDto queryRefreshCycleDto) {
        return refreshCycleBiz.queryByModel(queryRefreshCycleDto);
    }
}
