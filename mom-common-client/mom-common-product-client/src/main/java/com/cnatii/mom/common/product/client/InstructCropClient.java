package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.fallback.InstructCropClientFallback;
import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁剪指令单主表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@FeignClient(value = "${application.product.name}",  path = "/remote/product_instruct_crop", contextId = "InstructCropClient", fallback = InstructCropClientFallback.class)
public interface InstructCropClient {

    @PostMapping("/queryList")
    List<InstructCropViewDto> queryList(@RequestBody InstructCropQueryDto queryDto);
}
