package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.pdm.client.SampleProductionReportClient;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import org.springframework.stereotype.Component;

/**
 * <p>
 * 样衣产量报表表
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
@Component
public class SampleProductionReportClientFallback implements SampleProductionReportClient {

    @Override
    public boolean updateReport(SampleProductionReportModifyDto sampleProductionReportModifyDto) {
        throw new RuntimeException();
    }
}
