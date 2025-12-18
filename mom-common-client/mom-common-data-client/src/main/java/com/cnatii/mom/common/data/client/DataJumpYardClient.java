package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataJumpYardClientFallback;
import com.cnatii.mom.common.data.dto.query.DataJumpYardQueryDto;
import com.cnatii.mom.common.data.dto.view.DataJumpYardViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/jump-yard", contextId = "DataJumpYardClient", fallback = DataJumpYardClientFallback.class)
public interface DataJumpYardClient {


    /**
     * 款式匹配全局跳码配置
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/matchJumpYard")
    DataJumpYardViewDto matchJumpYard(@RequestBody DataJumpYardQueryDto queryDto);

}
