package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.FabricPickingDetailItemClientFallback;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailItemQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailItemViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 发货单明细 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/fabric_picking_detail_item", contextId = "FabricPickingDetailItemClient", fallback = FabricPickingDetailItemClientFallback.class)
public interface FabricPickingDetailItemClient {

    /**
     * 查询布料挑选明细项目
     *
     * @param fabricPickingDetailItemQueryDto 面料挑选明细项目查询dto
     * @return {@link List }<{@link FabricPickingDetailItemViewDto }>
     */
    @PostMapping("/queryFabricPickingDetailItem")
    public List<FabricPickingDetailItemViewDto> queryFabricPickingDetailItem(@RequestBody FabricPickingDetailItemQueryDto fabricPickingDetailItemQueryDto);

}
