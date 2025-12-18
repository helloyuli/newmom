package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RankStationClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 人机排位站位表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_rank_station", contextId = "RankStationClient", fallback = RankStationClientFallback.class)
public interface RankStationClient {

}
