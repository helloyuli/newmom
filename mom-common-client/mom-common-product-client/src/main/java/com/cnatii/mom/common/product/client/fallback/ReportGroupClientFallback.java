package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ReportGroupClient;
import com.cnatii.mom.common.product.dto.query.ReportGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportGroupViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 报工汇总表
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Component
public class ReportGroupClientFallback implements ReportGroupClient {

    @Override
    public Boolean recordGroup(String date) {
        throw new RuntimeException();
    }

    @Override
    public List<ReportGroupViewDto> queryList(ReportGroupQueryDto queryReportGroupDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchUpdate(List<ReportGroupViewDto> list) {
        throw new RuntimeException();
    }
}
