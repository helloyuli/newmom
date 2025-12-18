package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanInspectClientFallback;
import com.cnatii.mom.common.product.dto.modify.PrePlanInspectModifyDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 封样品检 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_inspect", contextId = "PrePlanInspectClient", fallback = PrePlanInspectClientFallback.class)
public interface PrePlanInspectClient {

    @PostMapping("/updateInspecResult")
    Boolean updateInspecResult(@RequestBody PrePlanInspectModifyDto inspectModifyDto);
}
