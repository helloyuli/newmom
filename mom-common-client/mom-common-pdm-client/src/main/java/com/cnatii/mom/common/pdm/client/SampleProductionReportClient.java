package com.cnatii.mom.common.pdm.client;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.pdm.client.fallback.SampleProductionReportClientFallback;
import com.cnatii.mom.common.pdm.dto.add.ModelPrintEmbroideryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleProductionReportQueryDto;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 样衣产量报表表 服务类
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.pdm.name}",  path = "/remote/pdm_sample_production_report", contextId = "SampleProductionReportClient", fallback = SampleProductionReportClientFallback.class)
public interface SampleProductionReportClient {
    /**
     * 批量添加
     *
     * @param
     * @return {@link Boolean }
     * @author hhm
     * @date 2024/12/02 09:33:07
     */
    @PutMapping("/updateReport")
    boolean updateReport(@RequestBody SampleProductionReportModifyDto sampleProductionReportModifyDto);
}
