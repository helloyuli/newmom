package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.AccountPostClientFallback;
import com.cnatii.mom.common.account.dto.query.AccountPostQueryDto;
import com.cnatii.mom.common.account.dto.view.AccountPostViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 岗位 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-09-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/post", contextId = "AccountPostClient", fallback = AccountPostClientFallback.class)
public interface AccountPostClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询参数
     * @return 岗位列表
     */
    @PostMapping("/queryList")
    List<AccountPostViewDto> queryList(@RequestBody AccountPostQueryDto queryDto);
}
