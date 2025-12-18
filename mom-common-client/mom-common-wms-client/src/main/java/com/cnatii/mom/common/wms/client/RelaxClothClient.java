package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.RelaxClothClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * WMS松布管理 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_relax_cloth", contextId = "RelaxClothClient", fallback = RelaxClothClientFallback.class)
public interface RelaxClothClient {

}
