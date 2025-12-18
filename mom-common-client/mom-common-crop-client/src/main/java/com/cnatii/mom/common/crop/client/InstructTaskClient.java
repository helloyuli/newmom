package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructTaskClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁剪指令任务表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-09
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_task", contextId = "InstructTaskClient", fallback = InstructTaskClientFallback.class)
public interface InstructTaskClient {

}
