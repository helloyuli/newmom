package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.AcceptancaRulesClientFallback;
import com.cnatii.mom.common.data.dto.query.AcceptancaRulesQueryDto;
import com.cnatii.mom.common.data.dto.view.AcceptancaRulesViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 仓储允收规则 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-05
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_acceptanca_rules", contextId = "AcceptancaRulesClient", fallback = AcceptancaRulesClientFallback.class)
public interface AcceptancaRulesClient {

    @PostMapping("/queryList")
    List<AcceptancaRulesViewDto> queryList(@RequestBody AcceptancaRulesQueryDto acceptancaRulesQueryDto);

}
