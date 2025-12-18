package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.MarkerPropClientFallback;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 唛架配比主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_marker_prop", contextId = "MarkerPropClient", fallback = MarkerPropClientFallback.class)
public interface MarkerPropClient {
    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link MarkerPropViewDto }>
     */
    @PostMapping("/queryList")
    List<MarkerPropViewDto> queryList(@RequestBody MarkerPropQueryDto queryDto);
}
