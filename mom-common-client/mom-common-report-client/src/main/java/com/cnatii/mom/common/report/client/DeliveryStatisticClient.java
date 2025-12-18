package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.DeliveryStatisticClientFallback;
import com.cnatii.mom.common.report.dto.params.ReportMatingStatisticQueryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-11-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_delivery_statistic", contextId = "DeliveryStatisticClient", fallback = DeliveryStatisticClientFallback.class)
public interface DeliveryStatisticClient {
    /**
     * 交货统计分析
     *
     * @param param
     * @return
     */
    @PostMapping("/deliveryStatisticAnalysis")
    Boolean deliveryStatisticAnalysis(@RequestBody ReportMatingStatisticQueryDto param);
}
