package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.ModelMessageConsumptionClientFallback;
import com.cnatii.mom.common.pdm.dto.query.ModelMessageConsumptionQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelMessageConsumptionViewDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;


/**
 * <p>
 * 款式消息消费表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-07-08
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}", path = "/remote/pdmModelMessageConsumption", contextId = "ModelMessageConsumptionClient", fallback = ModelMessageConsumptionClientFallback.class)
public interface ModelMessageConsumptionClient {


    @PostMapping("/queryMyMessageList")
    List<ModelMessageConsumptionViewDto> queryMyMessageList(@RequestBody @Valid ModelMessageConsumptionQueryDto queryDto);
}
