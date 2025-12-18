package com.cnatii.mom.account.service;


import com.cnatii.mom.common.account.dto.add.SimpleMenuAddDto;

/**
 * <p>
 * 快捷菜单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-09
 */
public interface SimpleMenuService {

    /**
     * 批量添加
     *
     * @param addDto 添加dto
     */
    void batchAdd (SimpleMenuAddDto addDto);
}
