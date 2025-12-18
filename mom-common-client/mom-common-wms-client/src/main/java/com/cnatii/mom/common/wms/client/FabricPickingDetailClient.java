package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.FabricPickingDetailClientFallback;
import com.cnatii.mom.common.wms.dto.query.FabricPickingDetailQueryDto;
import com.cnatii.mom.common.wms.dto.view.FabricPickingDetailViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 领料单明细 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/fabric_picking_detail", contextId = "FabricPickingDetailClient", fallback = FabricPickingDetailClientFallback.class)
public interface FabricPickingDetailClient {

    /**
     * 查询面料领用明细表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link FabricPickingDetailViewDto }>
     */
    @PostMapping("/queryFabricPickingDetailList")
    List<FabricPickingDetailViewDto> queryFabricPickingDetailList(@RequestBody FabricPickingDetailQueryDto queryDto);

}
