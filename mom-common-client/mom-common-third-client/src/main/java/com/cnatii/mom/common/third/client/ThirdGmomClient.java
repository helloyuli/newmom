package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.account.dto.gmom.MenuSyncGetViewDto;
import com.cnatii.mom.common.account.dto.gmom.MenuSyncPostDto;
import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.client.fallback.ThirdGmomClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 菜单同步客户端
 * </p>
 *
 * @author zhuangwj
 * @date 2025/12/03
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/gmom", contextId = "ThirdGmomClient", fallback = ThirdGmomClientFallback.class)
public interface ThirdGmomClient {

    /**
     * 调用目标环境菜单同步接口
     *
     * @param postDto 同步请求DTO
     * @return 同步结果
     */
    @PostMapping("/pushMenu")
    MenuSyncGetViewDto pushMenu(@RequestBody MenuSyncPostDto postDto);
}

