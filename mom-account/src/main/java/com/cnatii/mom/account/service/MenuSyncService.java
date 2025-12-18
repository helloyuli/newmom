package com.cnatii.mom.account.service;

import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;

/**
 * <p>
 * 菜单同步服务接口
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
public interface MenuSyncService {

    /**
     * 准备同步数据并调用目标环境接口
     *
     * @return 同步结果
     */
    MenuSyncGetViewDto pushSyncData(String menuId);

    /**
     * 同步菜单配置（接收数据包并同步）
     *
     * @param postDto 同步请求DTO（包含数据包）
     * @return 同步结果
     */
    MenuSyncGetViewDto syncMenu(MenuSyncPostDto postDto);
}

