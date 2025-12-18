package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.WarehouseAreaClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * WMS仓储库区表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_warehouse_area", contextId = "WarehouseAreaClient", fallback = WarehouseAreaClientFallback.class)
public interface WarehouseAreaClient {

}
