package com.cnatii.mom.system.service;


import com.cnatii.mom.common.system.dto.modify.WarningRoleModifyDto;
import com.cnatii.mom.common.system.dto.query.WarningRoleQueryDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleTimeViewDto;
import com.cnatii.mom.common.system.dto.view.WarningRoleViewDto;
import com.cnatii.mom.system.entity.WarningRoleTime;

import java.util.List;

/**
 * <p>
 * 消息预警规则表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-05
 */
public interface WarningRoleService {

    /**
     * 批量添加时间间隔
     *
     * @param modifyDto 修改数据
     * @return {@link WarningRoleViewDto }
     */
    WarningRoleViewDto batchAddTime(WarningRoleModifyDto modifyDto);

    /**
     * 根据主键查询目标数据
     *
     * @param id 身份证件
     * @return {@link WarningRoleViewDto }
     */
    WarningRoleViewDto queryById(String id);


    /**
     * 通过规则代码获取预警规则详情
     *
     * @param roleCode 角色代码
     * @return {@link WarningRoleViewDto }
     */
    WarningRoleViewDto queryByRoleCode(String roleCode);


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link WarningRoleViewDto }>
     */
    List<WarningRoleViewDto> queryList(WarningRoleQueryDto queryDto);

    /**
     * 根据预警表主键查询预警时间列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link WarningRoleViewDto }>
     */
    List<WarningRoleTimeViewDto> queryTimeList(WarningRoleQueryDto queryDto);
}
