package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.PdmMaterialClientFallback;
import com.cnatii.mom.common.pdm.dto.query.MaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.MaterialViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * pdm物料档案 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-07-09
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdm_material", contextId = "PdmMaterialClient", fallback = PdmMaterialClientFallback.class)
public interface PdmMaterialClient {

    @PostMapping("/queryList")
    List<MaterialViewDto> queryList(@RequestBody MaterialQueryDto queryDto);
}
