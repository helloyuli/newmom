package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.MarkerPropBedNumClientFallback;
import com.cnatii.mom.common.product.dto.query.MarkerPropBedNumQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBedNumViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 唛架配比床次尺码数量表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_marker_prop_bed_num", contextId = "MarkerPropBedNumClient", fallback = MarkerPropBedNumClientFallback.class)
public interface MarkerPropBedNumClient {

    /**
     * 查询列表
     *
     * @param queryDto 查询参数
     * @return 列表
     */
    @PostMapping("/queryList")
    List<MarkerPropBedNumViewDto> queryList(@RequestBody MarkerPropBedNumQueryDto queryDto);
}
