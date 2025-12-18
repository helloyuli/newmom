package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.CropDispatchClientFallback;
import com.cnatii.mom.common.crop.dto.query.CropDispatchQueryDto;
import com.cnatii.mom.common.crop.dto.view.CropDispatchViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 裁片收发 服务类
 * </p>
 *
 * @author csy
 * @since 2023-10-31
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/dispatch", contextId = "CropDispatchClient", fallback = CropDispatchClientFallback.class)
public interface CropDispatchClient {

    /**
     * 裁片外发列表查询
     *
     * @param queryDto 查询dto
     * @return {@link List}<{@link CropDispatchViewDto}>
     */
    @PostMapping("/queryList")
    List<CropDispatchViewDto> queryList(@RequestBody CropDispatchQueryDto queryDto);
}
