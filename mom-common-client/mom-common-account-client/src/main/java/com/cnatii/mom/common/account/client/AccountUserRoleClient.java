package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountUserRoleClientFallback;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 用户角色权限表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/userRole", contextId = "AccountUserRoleClient", fallback = AccountUserRoleClientFallback.class)
public interface AccountUserRoleClient {

    @PostMapping(value = "/queryList")
    List<AccountUserRoleViewDto> queryList(@RequestBody AccountUserRoleQueryDto queryDto);


    /**
     * 查询用户列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AccountUserViewDto }>
     */
    @PostMapping("/queryUserList")
    List<AccountUserViewDto> queryUserList(@RequestBody AccountUserRoleQueryDto queryDto);
}
