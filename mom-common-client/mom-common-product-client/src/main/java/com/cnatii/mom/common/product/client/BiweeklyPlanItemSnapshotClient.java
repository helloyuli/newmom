package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.BiweeklyPlanItemSnapshotClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 双周计划明细表推送副本 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_biweekly_plan_item_snapshot", contextId = "BiweeklyPlanItemSnapshotClient", fallback = BiweeklyPlanItemSnapshotClientFallback.class)
public interface BiweeklyPlanItemSnapshotClient {

}
