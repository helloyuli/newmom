package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InstructPackageCuttingClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 包次部位 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-10-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_instruct_package_cutting", contextId = "InstructPackageCuttingClient", fallback = InstructPackageCuttingClientFallback.class)
public interface InstructPackageCuttingClient {

}
