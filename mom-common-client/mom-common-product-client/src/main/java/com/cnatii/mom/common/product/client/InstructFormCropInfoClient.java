package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.InstructFormCropInfoClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 工作指令单裁剪信息设置表 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-19
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_instruct_form_crop_info", contextId = "InstructFormCropInfoClient", fallback = InstructFormCropInfoClientFallback.class)
public interface InstructFormCropInfoClient {

}
