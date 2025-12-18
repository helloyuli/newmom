package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.SyncUserClientFallback;
import com.cnatii.mom.common.account.dto.add.SyncMenuPostDto;
import com.cnatii.mom.common.account.dto.add.SyncUserPostDto;
import com.cnatii.mom.common.account.dto.query.SyncUserParam;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 同步用户客户端
 *
 * @author WangY
 * @date 2024/07/31
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/syncUser", contextId = "SyncUserClient", fallback = SyncUserClientFallback.class)
public interface SyncUserClient {


    /**
     * 同步用户
     *
     * @param postDto 发送数据到
     */
    @PostMapping("/user")
    void syncUser(@RequestBody SyncUserPostDto postDto);


    /**
     * 同步菜单
     *
     * @param postDto 发送数据到
     */
    @PostMapping("/menu")
    void syncMenu(@RequestBody SyncMenuPostDto postDto);

    /**
     * 获取用户同步请求信息
     *
     * @return {@link SyncUserPostDto }
     */
    @PostMapping("/requestSyncUserInfo")
    SyncUserPostDto requestSyncUserInfo(@RequestBody SyncUserParam param);


    /**
     * 获取菜单同步请求信息
     *
     * @return {@link SyncMenuPostDto }
     */
    @PostMapping("/requestSyncMenuInfo")
    SyncMenuPostDto requestSyncMenuInfo(@RequestBody SyncUserParam param);
}
