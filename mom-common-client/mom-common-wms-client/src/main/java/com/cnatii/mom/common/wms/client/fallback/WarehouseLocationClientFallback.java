package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.wms.client.WarehouseLocationClient;
import com.cnatii.mom.common.wms.dto.query.WarehouseLocationQueryDto;
import com.cnatii.mom.common.wms.dto.view.WarehouseLocationViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * WMS仓储库位表
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Component
public class WarehouseLocationClientFallback implements WarehouseLocationClient {

    @Override
    public List<WarehouseLocationViewDto> queryList(WarehouseLocationQueryDto queryDto) {
        throw new RuntimeException();
    }
}
