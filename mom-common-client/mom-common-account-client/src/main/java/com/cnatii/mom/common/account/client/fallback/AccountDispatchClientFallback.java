package com.cnatii.mom.common.account.client.fallback;

import com.cnatii.mom.common.account.client.AccountDispatchClient;
import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;
import org.springframework.stereotype.Component;

/**
 * 账户调度器
 *
 * @author WangY
 * @date 2023/09/11
 */
@Component
public class AccountDispatchClientFallback implements AccountDispatchClient {


    /**
     * 列表数据展现调度器
     *
     * @param queryDto 查询dto
     * @return {@link ViewCommonListDto}
     */
    @Override
    public ViewCommonListDto doListDispatch(QueryCommonTableDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
