package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.RelaxClothDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * WMS松布管理明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_relax_cloth_detail", contextId = "RelaxClothDetailClient", fallback = RelaxClothDetailClientFallback.class)
public interface RelaxClothDetailClient {

}
