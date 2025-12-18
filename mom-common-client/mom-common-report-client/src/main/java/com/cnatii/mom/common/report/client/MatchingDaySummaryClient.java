package com.cnatii.mom.common.report.client;

import com.cnatii.mom.common.report.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.report.client.fallback.MatchingDaySummaryClientFallback;
import com.cnatii.mom.common.report.dto.add.MatchingDaySummaryAddDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 配套日产量报表 服务类
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.report.name}",path = "/remote/report_matching_day_summary", contextId = "MatchingDaySummaryClient", fallback = MatchingDaySummaryClientFallback.class)
public interface MatchingDaySummaryClient {


    /**
     * 新增配套日产量报表
     * @param addDto
     * @return
     */
    @PostMapping({"/add"})
    Boolean add(@RequestBody MatchingDaySummaryAddDto addDto);

}
