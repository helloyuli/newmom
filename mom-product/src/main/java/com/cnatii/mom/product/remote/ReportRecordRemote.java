package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.product.dto.add.ReportRecordAddDto;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordViewDto;
import com.cnatii.mom.product.biz.ReportRecordBiz;
import com.cnatii.mom.product.entity.ReportRecord;
import com.cnatii.mom.product.service.ReportRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

/**
 * @author Coke
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/productReportRecord")
public class ReportRecordRemote {

    private final ReportRecordService recordServices;

    private final ReportRecordBiz recordBiz;


    /**
     * 查询报工记录数据
     *
     * @param reportRecordQueryDto
     * @return
     */
    @PostMapping("/queryList")
    public List<ReportRecordViewDto> queryList(@RequestBody ReportRecordQueryDto reportRecordQueryDto) {
        return recordServices.listDetail(reportRecordQueryDto);
    }


    /**
     * 删除报工数据数据
     *
     * @param ids
     * @return
     */
    @PostMapping("/batchDelete")
    public Boolean batchDelete(@RequestBody List<String> ids) {
        return recordBiz.removeByIds(ids);
    }

    /**
     * 新增报工记录数据
     *
     * @param addReportRecordDto
     * @return
     */
    @PostMapping("/add")
    public Boolean add(@RequestBody ReportRecordAddDto addReportRecordDto) {
        return recordServices.addCrop(addReportRecordDto);
    }

    /**
     * 配套统计
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/matingStatistic")
    public List<MatingStatisticViewDto> matingStatistic(@RequestBody MatingStatisticQueryDto queryDto) {
        return recordServices.matingStatistic(queryDto);
    }


    /**
     * 同步线外任务报工
     * @param localDate
     * @return
     */
    @PostMapping("reportRecordAddSummary")
    Boolean reportRecordAddSummary(@RequestBody LocalDate localDate){

        //按照时间查询为统计汇总的报表
        return recordServices.reportRecordAddSummary(localDate);
    }

    @PostMapping("/add/batch")
    public Boolean addBatch(@RequestBody List<ReportRecordAddDto> list) {
        return recordServices.addCropBatch(list);
    }

    @PostMapping("/count")
    Integer count(@RequestBody ReportRecordQueryDto queryDto){

        QueryWrapper<ReportRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("id");
        if (CollUtil.isNotEmpty(queryDto.getPrintIdList())){
            queryWrapper.in("print_id",queryDto.getPrintIdList());
        }
        if (StrUtil.isNotBlank(queryDto.getInstructFormMarkerPropId())){
            queryWrapper.eq("instruct_form_marker_prop_id",queryDto.getInstructFormMarkerPropId());
        }
        if (queryDto.getBedNumber() != null){
            queryWrapper.eq("bed_number",queryDto.getBedNumber());
        }

        return (int)recordBiz.count(queryWrapper);
    }

    /**
     * 按款查报工合计
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordViewDto }>
     */
    @PostMapping("/querySumCountByModelId")
    public List<ReportRecordViewDto> querySumCountByModelId(@RequestBody ReportRecordQueryDto queryDto){
        return recordBiz.querySumCountByModelId(queryDto);
    }

    /**
     * 查询指定工序报工数量
     *
     * @param queryDto 查询dto
     * @return {@link ReportRecordViewDto }
     */
    @PostMapping("/querySumCountByProcess")
    public ReportRecordViewDto querySumCountByProcess(@RequestBody ReportRecordQueryDto queryDto){
        return recordBiz.querySumCountByProcess(queryDto);
    }


}
