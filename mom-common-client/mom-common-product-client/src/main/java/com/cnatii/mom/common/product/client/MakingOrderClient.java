package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.MakingOrderClientFallback;
import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 生产制单表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_making_order", contextId = "MakingOrderClient", fallback = MakingOrderClientFallback.class)
public interface MakingOrderClient {

    /**
     * 按照条件查询制单列表
     *
     * @param queryDto 查询dto
     * @return 制单列表
     */
    @PostMapping("/queryList")
    List<MakingOrderViewDto> queryList(@RequestBody MakingOrderQueryDto queryDto);
}
