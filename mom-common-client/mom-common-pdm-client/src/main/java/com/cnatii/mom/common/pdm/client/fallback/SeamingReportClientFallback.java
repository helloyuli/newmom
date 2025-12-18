package com.cnatii.mom.common.pdm.client.fallback;

import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.pdm.client.SeamingReportClient;
import com.cnatii.mom.common.pdm.client.SeamingReportUserSummaryClient;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportQueryDto;
import org.springframework.stereotype.Component;

import java.util.HashMap;

/**
 * <p>
 * 缝制报工用户汇总表
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Component
public class SeamingReportClientFallback implements SeamingReportClient {

    @Override
    public HashMap<String, Integer> querySeamingPreJonReport(SeamingReportQueryDto queryDto) {
        throw new RuntimeException();
    }
}
