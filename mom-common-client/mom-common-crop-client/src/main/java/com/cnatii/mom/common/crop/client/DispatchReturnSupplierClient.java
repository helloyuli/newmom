package com.cnatii.mom.common.crop.client;

import com.cnatii.mom.common.crop.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.crop.client.fallback.DispatchReturnSupplierClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 裁片验片退供应商 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.crop.name}", path = "/remote/crop_dispatch_return_supplier", contextId = "DispatchReturnSupplierClient", fallback = DispatchReturnSupplierClientFallback.class)
public interface DispatchReturnSupplierClient {

}
