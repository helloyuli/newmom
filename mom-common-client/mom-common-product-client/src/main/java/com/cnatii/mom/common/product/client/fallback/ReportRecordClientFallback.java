package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ReportRecordClient;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 报工记录表
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@Component
public class ReportRecordClientFallback implements ReportRecordClient {

    @Override
    public List<ReportRecordViewDto> queryList(ReportRecordQueryDto reportRecordQueryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean batchDelete(List<String> ids) {
        throw new RuntimeException();
    }

    @Override
    public Boolean add(ReportRecordAddDto addReportRecordDto) {
        throw new RuntimeException();
    }

    @Override
    public List<MatingStatisticViewDto> matingStatistic(MatingStatisticQueryDto queryDto) {
        throw new RuntimeException();
    }

    @Override
    public Boolean reportRecordAddSummary(LocalDate localDate) {
        throw new RuntimeException();
    }

    @Override
    public Boolean addBatch(List<ReportRecordAddDto> list) {
        throw new RuntimeException();
    }

    @Override
    public Integer count(ReportRecordQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 按款查报工合计
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordViewDto }>
     */
    @Override
    public List<ReportRecordViewDto> querySumCountByModelId(ReportRecordQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 查询指定工序报工数量
     *
     * @param queryDto 查询dto
     * @return {@link ReportRecordViewDto }
     */
    @Override
    public ReportRecordViewDto querySumCountByProcess(ReportRecordQueryDto queryDto) {
        throw new RuntimeException();
    }
}
