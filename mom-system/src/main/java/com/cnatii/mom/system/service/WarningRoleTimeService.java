package com.cnatii.mom.system.service;


import com.cnatii.mom.common.system.dto.query.WarningRoleTimeQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;

import java.util.List;

/**
 * <p>
 * 消息预警规则时间表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
public interface WarningRoleTimeService {

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link WarningRoleTimeViewDto }>
     */
    List<WarningRoleTimeViewDto> queryList(WarningRoleTimeQueryDto queryDto);
}
