package com.cnatii.mom.account.service;

import com.cnatii.mom.common.account.dto.add.RoleLogAddDto;
import com.cnatii.mom.common.account.dto.query.RoleLogQueryDto;
import com.cnatii.mom.common.account.dto.view.RoleLogViewDto;
import com.github.pagehelper.PageInfo;

/**
 * <p>
 * 角色调整记录表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-11
 */
public interface RoleLogService {


    /**
     * 分页查询角色调整记录表
     *
     * @param queryRoleLogDto 查询角色日志dto
     * @return {@link PageInfo}<{@link RoleLogViewDto}>
     */
    PageInfo<RoleLogViewDto> queryPage(RoleLogQueryDto queryRoleLogDto);


    /**
     * 初始化角色调整记录并保存
     *
     * @param roleId       角色主键
     * @param operatorType 操作类型
     * @param memo         备注
     */
    void initAndSave(String roleId, Integer operatorType, String memo);
}
