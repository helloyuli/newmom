package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.MatingStatisticPartOperateClientFallback;
import org.springframework.cloud.openfeign.FeignClient;


/**
 * <p>
 * 报工记录配套裁片参与表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-03-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_mating_statistic_part_operate", contextId = "MatingStatisticPartOperateClient", fallback = MatingStatisticPartOperateClientFallback.class)
public interface MatingStatisticPartOperateClient {

}
