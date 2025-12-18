package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ReportRecordCropClientFallback;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 配套线外报工记录表 服务类
 * </p>
 *
 * @author liyang
 * @since 2024-05-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_report_record_crop", contextId = "ReportRecordCropClient", fallback = ReportRecordCropClientFallback.class)
public interface ReportRecordCropClient {


    /**
     * 查询报工记录数据
     *
     * @param recordCropQueryDto
     * @return
     */
    @PostMapping("/queryList")
    List<ReportRecordCropViewDto> queryList(@RequestBody ReportRecordCropQueryDto recordCropQueryDto);


    /**
     * 通过款去查
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @PostMapping("/querySumCountByModelIdAndNextId")
    List<ReportRecordCropViewDto> querySumCountByModelIdAndNextId(@RequestBody ReportRecordCropQueryDto queryDto);


    /**
     * 按天查询指定工段的报工记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @PostMapping("/querySumCountByDay")
    List<ReportRecordCropViewDto> querySumCountByDay(@RequestBody ReportRecordCropQueryDto queryDto);

    /**
     * 通过款号和时间分组，查询各组，各个款的对应报工数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @PostMapping("/querySumCountByDayAndModelCode")
    List<ReportRecordCropViewDto> querySumCountByDayAndModelCode(@RequestBody ReportRecordCropQueryDto queryDto);

    /**
     * 配套报工自动计算校验审核
     *
     * @param localDateList 日期列表
     * @return {@link String }
     */
    @PostMapping("/examineProcessByDateList")
    String examineProcessByDateList(@RequestBody List<LocalDate> localDateList);

    /**
     * @param ids
     * @return
     */
    @PostMapping("/batchUpdateStatusEnd")
    void batchUpdateStatusEnd(@RequestBody List<String> ids);


    /**
     * 批量修改报工记录
     *
     * @param modifyDtos 修改dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @PostMapping("/updateBatchById")
    Boolean updateBatchById(@RequestBody List<ReportRecordCropModifyDto> modifyDtos);
}
