package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PreSampleMaterialManagementClientFallback;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 封样物料管理 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-10-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_pre_sample_material_management", contextId = "PreSampleMaterialManagementClient", fallback = PreSampleMaterialManagementClientFallback.class)
public interface PreSampleMaterialManagementClient {

    @PostMapping("/queryList")
    List<PreSampleMaterialManagementViewDto> queryList(@RequestBody PreSampleMaterialManagementQueryDto queryDto);
}
