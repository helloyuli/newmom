package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountUserRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountUserRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountUserRoleViewDto;
import com.cnatii.mom.common.account.dto.view.AccountUserViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 用户角色权限表
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Component
public class AccountUserRoleClientFallback implements AccountUserRoleClient {

    @Override
    public List<AccountUserRoleViewDto> queryList(AccountUserRoleQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询用户列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AccountUserViewDto }>
     */
    @Override
    public List<AccountUserViewDto> queryUserList(AccountUserRoleQueryDto queryDto) {
        throw new RuntimeException();
    }
}
