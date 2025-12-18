package com.cnatii.mom.common.report.client.fallback;

import com.cnatii.mom.common.report.client.MatchingDaySummaryClient;
import com.cnatii.mom.common.report.dto.add.MatchingDaySummaryAddDto;
import org.springframework.stereotype.Component;


import java.util.List;

/**
 * <p>
 * 配套日产量报表
 * </p>
 *
 * @author lfh
 * @since 2025-09-11
 */
@Component
public class MatchingDaySummaryClientFallback implements MatchingDaySummaryClient {

    @Override
    public Boolean add(MatchingDaySummaryAddDto addDto) {
        return false;
    }
}
