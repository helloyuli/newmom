package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.ReportRecordCropClient;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 配套线外报工记录表
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@Component
public class ReportRecordCropClientFallback implements ReportRecordCropClient {

    @Override
    public List<ReportRecordCropViewDto> queryList(ReportRecordCropQueryDto recordCropQueryDto) {
        throw new RuntimeException();
    }

    /**
     * 通过款去查
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @Override
    public List<ReportRecordCropViewDto> querySumCountByModelIdAndNextId(ReportRecordCropQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 按天查询指定工段的报工记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @Override
    public List<ReportRecordCropViewDto> querySumCountByDay(ReportRecordCropQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 通过款号和时间分组，查询各组，各个款的对应报工数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @Override
    public List<ReportRecordCropViewDto> querySumCountByDayAndModelCode(ReportRecordCropQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 配套报工自动计算校验审核
     *
     * @param localDateList 日期列表
     * @return
     */
    @Override
    public String examineProcessByDateList(List<LocalDate> localDateList) {
        throw new RuntimeException();
    }

    @Override
    public void batchUpdateStatusEnd(List<String> ids) {
        throw new RuntimeException();
    }

    @Override
    public Boolean updateBatchById(List<ReportRecordCropModifyDto> modifyDtos) {
        throw new RuntimeException();
    }
}
