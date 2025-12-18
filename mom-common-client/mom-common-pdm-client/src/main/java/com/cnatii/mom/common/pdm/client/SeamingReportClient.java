package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.SeamingReportClientFallback;
import com.cnatii.mom.common.pdm.client.fallback.SeamingReportUserSummaryClientFallback;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportQueryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;

/**
 * <p>
 * 缝制报工用户汇总表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}",  path = "/remote/pdm_seaming_report", contextId = "SeamingReportClient", fallback = SeamingReportClientFallback.class)
public interface SeamingReportClient {

    @PostMapping("/querySeamingPreJonReport")
    HashMap<String, Integer> querySeamingPreJonReport(@RequestBody SeamingReportQueryDto queryDto);
}
