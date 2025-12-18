package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RankStationHisClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 人机排位站位表-历史表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_rank_station_his", contextId = "RankStationHisClient", fallback = RankStationHisClientFallback.class)
public interface RankStationHisClient {

}
