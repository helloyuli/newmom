package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountTenantClient;
import com.cnatii.mom.common.account.dto.view.AccountTenantViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 租户表
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Component
public class AccountTenantClientFallback implements AccountTenantClient {

    @Override
    public AccountTenantViewDto queryByTenantId(String tenantId) {
        return null;
    }

    @Override
    public List<AccountTenantViewDto> queryList() {
        return null;
    }
}
