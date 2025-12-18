package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.fallback.ProcessRouteClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 工艺路线表 服务类
 * </p>
 *
 * @author dsj
 * @since 2025-06-11
 */
@FeignClient(value = "${application.product.name}", path = "/remote/product_process_route", contextId = "ProcessRouteClient", fallback = ProcessRouteClientFallback.class)
public interface ProcessRouteClient {
                                                                                                                                                                                                                                                                    
}
