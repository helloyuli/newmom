package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductMasterPlanClientFallback;
import com.cnatii.mom.common.product.dto.query.MasterPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.MasterPlanViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 主计划表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-05-25
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_master_plan", contextId = "ProductMasterPlanClient", fallback = ProductMasterPlanClientFallback.class)
public interface ProductMasterPlanClient {

    @PostMapping("/queryList")
    public List<MasterPlanViewDto> queryList(@RequestBody MasterPlanQueryDto masterPlanQueryVo);

}
