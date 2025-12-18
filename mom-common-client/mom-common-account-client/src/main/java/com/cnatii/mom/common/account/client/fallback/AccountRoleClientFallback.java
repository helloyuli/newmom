package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountRoleClient;
import com.cnatii.mom.common.account.dto.query.AccountRoleQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountRoleViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 角色权限表
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Component
public class AccountRoleClientFallback implements AccountRoleClient {

    @Override
    public List<AccountRoleViewDto> queryList(AccountRoleQueryDto queryDto) {
        throw new RuntimeException();
    }
}
