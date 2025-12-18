package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ModelPackageInfoClientFallback;
import com.cnatii.mom.common.product.dto.add.ModelPackageInfoCopyDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 款式包装表 服务类
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productModelPackageInfo", contextId = "ModelPackageInfoClient", fallback = ModelPackageInfoClientFallback.class)
public interface ModelPackageInfoClient {

    @PostMapping("/copyModelPackageInfo")
    boolean copyModelPackageInfo(@RequestBody ModelPackageInfoCopyDto packageInfoCopyDto);
}
