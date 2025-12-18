package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountTenantClientFallback;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

/**
 * <p>
 * 租户表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/tenant", contextId = "AccountTenantClient", fallback = AccountTenantClientFallback.class)
public interface AccountTenantClient {

    /**
     * 根据租户id获取租户详情
     *
     * @param tenantId 租户id
     * @return 结果
     */
    @GetMapping("/{tenantId}")
    AccountTenantViewDto queryByTenantId(@PathVariable("tenantId") String tenantId);

    /**
     * 获取租户列表
     *
     * @return 结果
     */
    @GetMapping("/list-all")
    List<AccountTenantViewDto> queryList();

}
