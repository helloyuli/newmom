package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.FabricAdjustmentClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 面料调整单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_fabric_adjustment", contextId = "FabricAdjustmentClient", fallback = FabricAdjustmentClientFallback.class)
public interface FabricAdjustmentClient {

}
