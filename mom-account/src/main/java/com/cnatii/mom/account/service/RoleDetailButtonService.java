package com.cnatii.mom.account.service;


import com.cnatii.mom.common.account.dto.add.RoleDetailButtonAddDto;

/**
 * <p>
 * 权限详情按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-08
 */
public interface RoleDetailButtonService {


    /**
     * 新增按钮
     *
     * @param addDto 添加dto
     */
    void create(RoleDetailButtonAddDto addDto);


    /**
     * 删除按钮
     *
     * @param addDto 添加dto
     */
    void delete(RoleDetailButtonAddDto addDto);
}
