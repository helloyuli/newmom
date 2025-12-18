package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ReportRecordClientFallback;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productReportRecord", contextId = "ReportRecordClient", fallback = ReportRecordClientFallback.class)
public interface ReportRecordClient {


    /**
     * 查询报工记录数据
     *
     * @param reportRecordQueryDto
     * @return
     */
    @PostMapping("/queryList")
    public List<ReportRecordViewDto> queryList(@RequestBody ReportRecordQueryDto reportRecordQueryDto);


    /**
     * 删除报工数据数据
     *
     * @param ids
     * @return
     */
    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> ids);

    /**
     * 新增报工记录数据
     *
     * @param addReportRecordDto
     * @return
     */
    @PostMapping("/add")
    Boolean add(@RequestBody ReportRecordAddDto addReportRecordDto);

    /**
     * 配套统计
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/matingStatistic")
    List<MatingStatisticViewDto> matingStatistic(@RequestBody MatingStatisticQueryDto queryDto);

    /**
     * 同步线外任务报工
     *
     * @param localDate
     * @return
     */
    @PostMapping("reportRecordAddSummary")
    Boolean reportRecordAddSummary(@RequestBody LocalDate localDate);

    /**
     * 批量新增报工记录数据
     *
     * @param list
     * @return
     */
    @PostMapping("/add/batch")
    Boolean addBatch(@RequestBody List<ReportRecordAddDto> list);

    @PostMapping("/count")
    Integer count(@RequestBody ReportRecordQueryDto queryDto);

    /**
     * 按款查报工合计
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordViewDto }>
     */
    @PostMapping("/querySumCountByModelId")
    List<ReportRecordViewDto> querySumCountByModelId(@RequestBody ReportRecordQueryDto queryDto);

    /**
     * 查询指定工序报工数量
     *
     * @param queryDto 查询dto
     * @return {@link ReportRecordViewDto }
     */
    @PostMapping("/querySumCountByProcess")
    ReportRecordViewDto querySumCountByProcess(@RequestBody ReportRecordQueryDto queryDto);
}
