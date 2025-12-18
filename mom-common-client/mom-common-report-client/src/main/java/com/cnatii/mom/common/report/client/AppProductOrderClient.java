package com.cnatii.mom.common.report.client;


import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.AppProductOrderFallback;
import com.cnatii.mom.common.report.dto.query.AppProductOrderQueryDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}", path = "/remote/report_app_product_order", contextId = "AppProductOrderClient", fallback = AppProductOrderFallback.class)
public interface AppProductOrderClient {

    /**
     * 查询日生产列表 (新)
     * @Version 2.0
     * @return {@link RestResult}<{@link List}<>>
     */
    @PostMapping({"/queryDayProductionListNew"})
    Boolean queryDayProductionListNew(@RequestBody AppProductOrderQueryDto queryVo);

}
