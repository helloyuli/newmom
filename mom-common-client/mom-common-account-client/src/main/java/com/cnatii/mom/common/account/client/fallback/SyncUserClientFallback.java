package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.SyncUserClient;
import com.cnatii.mom.common.account.dto.add.SyncMenuPostDto;
import com.cnatii.mom.common.account.dto.add.SyncUserPostDto;
import com.cnatii.mom.common.account.dto.query.SyncUserParam;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 同步用户客户端回退
 *
 * @author WangY
 * @date 2024/07/31
 */
@Component
public class SyncUserClientFallback implements SyncUserClient {
    /**
     * 同步用户
     *
     * @param postDto 发送数据到
     */
    @Override
    public void syncUser(SyncUserPostDto postDto) {
        throw new RuntimeException();
    }

    /**
     * 同步菜单
     *
     * @param postDto 发送数据到
     */
    @Override
    public void syncMenu(SyncMenuPostDto postDto) {
        throw new RuntimeException();
    }

    /**
     * 获取用户同步请求信息
     *
     * @return {@link SyncUserPostDto }
     */
    @Override
    public SyncUserPostDto requestSyncUserInfo(@RequestBody SyncUserParam param) {
        throw new RuntimeException();
    }

    /**
     * 获取菜单同步请求信息
     *
     * @return {@link SyncMenuPostDto }
     */
    @Override
    public SyncMenuPostDto requestSyncMenuInfo(@RequestBody SyncUserParam param) {
        throw new RuntimeException();
    }
}
