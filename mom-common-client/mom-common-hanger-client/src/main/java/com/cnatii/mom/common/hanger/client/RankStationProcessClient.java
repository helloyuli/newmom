package com.cnatii.mom.common.hanger.client;

import com.cnatii.mom.common.hanger.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.hanger.client.fallback.RankStationProcessClientFallback;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessQueryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 人机排位站位工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-11-26
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.hanger.name}", path = "/remote/hanger_rank_station_process", contextId = "RankStationProcessClient", fallback = RankStationProcessClientFallback.class)
public interface RankStationProcessClient {


    /**
     * 删除指定记录
     *
     * @param queryDto 查询dto
     */
    @PostMapping("/remove")
    void remove(@RequestBody RankStationProcessQueryDto queryDto);
}
