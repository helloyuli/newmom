package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmMaterialPickingDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 物料领料明细 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-09
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_material_picking_detail", contextId = "PdmMaterialPickingDetailClient", fallback = PdmMaterialPickingDetailClientFallback.class)
public interface PdmMaterialPickingDetailClient {

}
