package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.RestockPlanDetailClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 补裁计划明细表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-22
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_restock_plan_detail", contextId = "RestockPlanDetailClient", fallback = RestockPlanDetailClientFallback.class)
public interface RestockPlanDetailClient {
                                                                                                                                                                                                                                                                    
}
