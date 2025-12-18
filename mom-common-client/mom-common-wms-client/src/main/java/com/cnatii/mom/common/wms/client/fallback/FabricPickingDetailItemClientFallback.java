package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.wms.client.FabricPickingDetailItemClient;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 发货单明细
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Component
public class FabricPickingDetailItemClientFallback implements FabricPickingDetailItemClient {


    @Override
    public List<FabricPickingDetailItemViewDto> queryFabricPickingDetailItem(FabricPickingDetailItemQueryDto fabricPickingDetailItemQueryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
