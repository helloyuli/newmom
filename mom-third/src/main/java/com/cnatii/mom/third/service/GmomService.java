package com.cnatii.mom.third.service;

import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;

/**
 * <p>
 * 菜单同步第三方服务接口（封装HTTP调用）
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
public interface GmomService {
    /**
     * 接收菜单同步接口
     */
    MenuSyncGetViewDto syncMenu(MenuSyncPostDto postDto);
    /**
     * 调用目标环境菜单同步接口
     *
     * @param postDto 同步请求DTO
     * @return 同步结果
     */
    MenuSyncGetViewDto pushMenu(MenuSyncPostDto postDto);
}

