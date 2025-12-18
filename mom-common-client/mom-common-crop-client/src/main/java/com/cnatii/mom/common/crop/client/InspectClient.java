package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InspectClientFallback;
import com.cnatii.mom.common.crop.dto.query.InspectQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁剪检验 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_inspect", contextId = "InspectClient", fallback = InspectClientFallback.class)
public interface InspectClient {

    @PostMapping("/queryList")
    List<InspectViewDto> queryList(@RequestBody InspectQueryDto queryDto);
}
