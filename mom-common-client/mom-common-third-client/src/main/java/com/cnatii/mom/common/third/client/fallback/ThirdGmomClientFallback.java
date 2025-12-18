package com.cnatii.mom.common.third.client.fallback;

import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.common.third.client.ThirdGmomClient;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 菜单同步客户端降级处理
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@Component
public class ThirdGmomClientFallback implements ThirdGmomClient {

    @Override
    public MenuSyncGetViewDto pushMenu(MenuSyncPostDto postDto) {
        throw new RuntimeException("菜单同步服务调用失败，请稍后重试");
    }
}

