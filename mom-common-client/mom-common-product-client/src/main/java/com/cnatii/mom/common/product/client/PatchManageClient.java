package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.PatchManageClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 补片管理表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-09-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_patch_manage", contextId = "com.cnatii.mom.common.product.client.PatchManageClient", fallback = PatchManageClientFallback.class)
public interface PatchManageClient {

}
