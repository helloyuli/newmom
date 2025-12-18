package com.cnatii.mom.account.service;


import com.cnatii.mom.common.account.dto.add.MenuColumnAddDto;

/**
 * <p>
 * 菜单显示列表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-07
 */
public interface MenuColumnService {

    /**
     * 添加菜单显示列记录
     *
     * @param menuColumnAddDto 菜单列添加数据到
     * @return {@link Boolean}
     */
    Boolean add(MenuColumnAddDto menuColumnAddDto);


    /**
     * 删除显示列
     *
     * @param id 身份证件
     * @return {@link Boolean}
     */
    Boolean delete(String id);
}
