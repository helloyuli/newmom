package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.wms.client.FabricPickingDetailClient;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 领料单明细
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@Component
public class FabricPickingDetailClientFallback implements FabricPickingDetailClient {

    @Override
    public List<FabricPickingDetailViewDto> queryFabricPickingDetailList(FabricPickingDetailQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }
}
