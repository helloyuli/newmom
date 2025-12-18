package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountSysClientClientFallback;
import com.cnatii.mom.common.account.dto.query.AccountSysClientQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 系统授权表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/sysClient", contextId = "AccountSysClientClient", fallback = AccountSysClientClientFallback.class)
public interface AccountSysClientClient {


    /**
     * 根据客户端id获取客户端详情
     *
     * @param clientId 客户端id
     * @return 客户端对象
     */
    @GetMapping("/{id}")
    AccountSysClientViewDto queryByClientId(@PathVariable("id") String clientId);

    /**
     * 根据参数获取客户端详情
     *
     * @param queryDto 客户端id
     * @return 客户端对象
     */
    @PostMapping("/queryByModel")
    AccountSysClientViewDto queryByModel(@RequestBody AccountSysClientQueryDto queryDto);

}
