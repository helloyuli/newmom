package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RankStationProcessHisClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 人机排位站位工序表-历史表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_rank_station_process_his", contextId = "RankStationProcessHisClient", fallback = RankStationProcessHisClientFallback.class)
public interface RankStationProcessHisClient {

}
