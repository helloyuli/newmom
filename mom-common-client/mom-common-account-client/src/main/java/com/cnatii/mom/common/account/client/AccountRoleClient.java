package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountRoleClientFallback;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 角色权限表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/role", contextId = "AccountRoleClient", fallback = AccountRoleClientFallback.class)
public interface AccountRoleClient {

    @PostMapping(value = "/queryList")
    List<AccountRoleViewDto> queryList(@RequestBody AccountRoleQueryDto queryDto);
}
