package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.BrandStandardRatioClientFallback;
import com.cnatii.mom.common.data.dto.query.BrandStandardRatioQueryDto;
import com.cnatii.mom.common.data.dto.view.BrandStandardRatioViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 品牌订单标准比例表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-04-03
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_brand_standard_ratio", contextId = "BrandStandardRatioClient", fallback = BrandStandardRatioClientFallback.class)
public interface BrandStandardRatioClient {


    @PostMapping(value = "/queryList")
    List<BrandStandardRatioViewDto> queryList(@RequestBody BrandStandardRatioQueryDto queryDto);
}
