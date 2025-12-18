package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.ClothingTypeClientFallback;
import com.cnatii.mom.common.data.dto.query.ClothingTypeQueryDto;
import com.cnatii.mom.common.data.dto.view.ClothingTypeViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 针布类别 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_clothing_type", contextId = "ClothingTypeClient", fallback = ClothingTypeClientFallback.class)
public interface ClothingTypeClient {


    @PostMapping(value = "/queryModel")
    ClothingTypeViewDto queryModel(@RequestBody ClothingTypeQueryDto queryDto);


}
