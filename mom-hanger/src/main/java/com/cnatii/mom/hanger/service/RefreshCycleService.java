package com.cnatii.mom.hanger.service;

import com.cnatii.mom.common.hanger.dto.query.RefreshCycleQueryDto;
import com.cnatii.mom.hanger.entity.RefreshCycle;

/**
 * <p>
 * 衣架周期检测表 服务类
 * </p>
 *
 * @author csy
 * @since 2024-01-15
 */
public interface RefreshCycleService {

    /**
     * 查询周期配置数据
     *
     * @return
     */
    RefreshCycle queryByModel(RefreshCycleQueryDto queryRefreshCycleDto);
}
