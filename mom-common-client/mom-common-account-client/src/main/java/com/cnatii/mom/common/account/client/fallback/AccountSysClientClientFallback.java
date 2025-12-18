package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountSysClientClient;
import com.cnatii.mom.common.account.dto.query.AccountSysClientQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountSysClientViewDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 系统授权表
 * </p>
 *
 * @author liyang
 * @since 2023-09-14
 */
@Component
public class AccountSysClientClientFallback implements AccountSysClientClient {

    @Override
    public AccountSysClientViewDto queryByClientId(String clientId) {
        return null;
    }

    @Override
    public AccountSysClientViewDto queryByModel(AccountSysClientQueryDto queryDto) {
        return null;
    }
}
