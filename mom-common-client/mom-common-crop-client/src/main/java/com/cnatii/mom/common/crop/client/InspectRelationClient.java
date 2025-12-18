package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.InspectRelationClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 裁剪检验关联表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_inspect_relation", contextId = "InspectRelationClient", fallback = InspectRelationClientFallback.class)
public interface InspectRelationClient {

}
