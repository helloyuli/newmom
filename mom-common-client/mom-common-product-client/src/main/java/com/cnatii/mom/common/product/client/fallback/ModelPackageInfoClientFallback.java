package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ModelPackageInfoClient;
import com.cnatii.mom.common.product.dto.add.ModelPackageInfoCopyDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 款式包装表
 * </p>
 *
 * @author WangY
 * @since 2025-01-07
 */
@Component
public class ModelPackageInfoClientFallback implements ModelPackageInfoClient {

    @Override
    public boolean copyModelPackageInfo(ModelPackageInfoCopyDto packageInfoCopyDto) {
        throw new RuntimeException("访问接口异常");
    }
}
