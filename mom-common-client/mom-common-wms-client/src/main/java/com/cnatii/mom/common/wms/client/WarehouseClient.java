package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.WarehouseClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * WMS仓库表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_warehouse", contextId = "WarehouseClient", fallback = WarehouseClientFallback.class)
public interface WarehouseClient {

}
