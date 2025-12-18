package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.TeamPositioningClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 班组定位 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_team_positioning", contextId = "TeamPositioningClient", fallback = TeamPositioningClientFallback.class)
public interface TeamPositioningClient {

}
