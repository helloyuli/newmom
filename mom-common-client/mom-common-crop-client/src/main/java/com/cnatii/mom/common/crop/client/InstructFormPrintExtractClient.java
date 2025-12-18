package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructFormPrintExtractClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁片抽包记录 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}",  path = "/remote/crop_instruct_form_print_extract", contextId = "InstructFormPrintExtractClient", fallback = InstructFormPrintExtractClientFallback.class)
public interface InstructFormPrintExtractClient {

}
