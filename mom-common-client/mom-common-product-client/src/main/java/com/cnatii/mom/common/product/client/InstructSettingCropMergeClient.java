package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.InstructSettingCropMergeClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 工作指令单裁剪信息合并表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_instruct_setting_crop_merge", contextId = "InstructSettingCropMergeClient", fallback = InstructSettingCropMergeClientFallback.class)
public interface InstructSettingCropMergeClient {

}
