package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PrePlanSizeClientFallback;
import com.cnatii.mom.common.product.dto.query.PrePlanSizeQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanSizeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 产前计划-尺码 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_plan_size", contextId = "PrePlanSizeClient", fallback = PrePlanSizeClientFallback.class)
public interface PrePlanSizeClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询参数
     * @return 列表
     */
    @PostMapping("/queryList")
    List<PrePlanSizeViewDto> queryList(@RequestBody PrePlanSizeQueryDto queryDto);
}
