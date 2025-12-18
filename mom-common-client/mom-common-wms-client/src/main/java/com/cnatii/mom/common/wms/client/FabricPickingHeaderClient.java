package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.FabricPickingHeaderClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 面料领料单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_fabric_picking_header", contextId = "FabricPickingHeaderClient", fallback = FabricPickingHeaderClientFallback.class)
public interface FabricPickingHeaderClient {

}
