package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.BiweeklyPlanDateSnapshotClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 双周计划日期关联表推送副本 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_biweekly_plan_date_snapshot", contextId = "BiweeklyPlanDateSnapshotClient", fallback = BiweeklyPlanDateSnapshotClientFallback.class)
public interface BiweeklyPlanDateSnapshotClient {

}
