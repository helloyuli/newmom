package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.SchedulingPlanItemClientFallback;
import com.cnatii.mom.common.pdm.client.fallback.SeamingReportUserSummaryClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 缝制报工用户汇总表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}",  path = "/remote/pdm_seaming_report_user_summary", contextId = "SeamingReportUserSummaryClient", fallback = SeamingReportUserSummaryClientFallback.class)
public interface SeamingReportUserSummaryClient {

}
