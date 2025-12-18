package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountDispatchClientFallback;
import com.cnatii.mom.common.lower.dto.query.QueryCommonTableDto;
import com.cnatii.mom.common.lower.dto.view.ViewCommonListDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * 账户调度器
 *
 * @author WangY
 * @date 2023/09/11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/dispatch", contextId = "AccountDispatchClient", fallback = AccountDispatchClientFallback.class)
public interface AccountDispatchClient {

    /**
     * 列表数据展现调度器
     *
     * @param queryDto 查询dto
     * @return {@link ViewCommonListDto}
     */
    @PostMapping("/list")
    ViewCommonListDto doListDispatch(@RequestBody QueryCommonTableDto queryDto);


}
