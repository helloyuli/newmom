package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructFromAllClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁剪指令任务表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_from_all", contextId = "InstructFromAllClient", fallback = InstructFromAllClientFallback.class)
public interface InstructFromAllClient {

}
