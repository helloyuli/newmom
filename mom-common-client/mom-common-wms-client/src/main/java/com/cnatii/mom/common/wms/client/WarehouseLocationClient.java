package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.WarehouseLocationClientFallback;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * WMS仓储库位表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_warehouse_location", contextId = "WarehouseLocationClient", fallback = WarehouseLocationClientFallback.class)
public interface WarehouseLocationClient {

    @PostMapping("/queryList")
    List<WarehouseLocationViewDto> queryList(@RequestBody WarehouseLocationQueryDto queryDto);
}
