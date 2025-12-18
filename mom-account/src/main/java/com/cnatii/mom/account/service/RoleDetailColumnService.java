package com.cnatii.mom.account.service;


import com.cnatii.mom.common.account.dto.add.RoleDetailColumnAddDto;

/**
 * <p>
 * 权限详情显示列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
public interface RoleDetailColumnService {

    /**
     * 新增显示列
     *
     * @param addDto 添加dto
     */
    void create(RoleDetailColumnAddDto addDto);

    /**
     * 删除显示列
     *
     * @param addDto 添加dto
     */
    void delete(RoleDetailColumnAddDto addDto);
}
