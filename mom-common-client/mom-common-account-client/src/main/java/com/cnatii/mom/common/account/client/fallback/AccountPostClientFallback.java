package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountPostClient;
import com.cnatii.mom.common.account.dto.query.AccountPostQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountPostViewDto;
import com.cnatii.mom.common.core.exception.ServiceException;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 岗位
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@Component
public class AccountPostClientFallback implements AccountPostClient {

    @Override
    public List<AccountPostViewDto> queryList(AccountPostQueryDto queryDto) {
        throw new RuntimeException("查询岗位列表失败");
    }
}
