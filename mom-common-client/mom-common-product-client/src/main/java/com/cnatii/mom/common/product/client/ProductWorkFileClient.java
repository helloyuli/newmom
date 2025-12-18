package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductWorkFileClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 生产文件库 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_work_file", contextId = "ProductWorkFileClient", fallback = ProductWorkFileClientFallback.class)
public interface ProductWorkFileClient {

}
