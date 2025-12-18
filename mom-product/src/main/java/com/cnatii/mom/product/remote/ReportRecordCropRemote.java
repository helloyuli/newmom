package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.cnatii.mom.common.core.utils.ListUtils;
import com.cnatii.mom.common.enums.hanger.YieldApproveStatus;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropViewDto;
import com.cnatii.mom.product.biz.ReportRecordCropBiz;
import com.cnatii.mom.product.entity.ReportRecordCrop;
import com.cnatii.mom.product.mapper.ReportRecordCropMapper;
import com.cnatii.mom.product.service.ReportRecordCropService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * @author Coke
 */

@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/product_report_record_crop")
public class ReportRecordCropRemote {


    private final ReportRecordCropBiz reportRecordCropBiz;
    private final ReportRecordCropService reportRecordCropService;

    /**
     * 查询报工记录数据
     *
     * @param recordCropQueryDto
     * @return
     */
    @PostMapping("/queryList")
    public List<ReportRecordCropViewDto> queryList(@RequestBody ReportRecordCropQueryDto recordCropQueryDto) {
        return ReportRecordCropMapper.INSTANCE.entityList2ViewDtoList(reportRecordCropBiz.queryList(recordCropQueryDto));
    }

    /**
     * 通过款去查
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @PostMapping("/querySumCountByModelIdAndNextId")
    public List<ReportRecordCropViewDto> querySumCountByModelIdAndNextId(@RequestBody ReportRecordCropQueryDto queryDto) {
        return reportRecordCropBiz.querySumCountByModelIdAndNextId(queryDto);
    }


    /**
     * 按天查询指定工段的报工记录
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @PostMapping("/querySumCountByDay")
    public List<ReportRecordCropViewDto> querySumCountByDay(@RequestBody ReportRecordCropQueryDto queryDto) {
        List<ReportRecordCrop> reportRecordCrops = reportRecordCropBiz.querySumCountByDay(queryDto);
        return ReportRecordCropMapper.INSTANCE.entityList2ViewDtoList(reportRecordCrops);
    }


    /**
     * 通过款号和时间分组，查询各组，各个款的对应报工数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @PostMapping("/querySumCountByDayAndModelCode")
    public List<ReportRecordCropViewDto> querySumCountByDayAndModelCode(@RequestBody ReportRecordCropQueryDto queryDto) {
        List<ReportRecordCrop> reportRecordCrops = reportRecordCropBiz.querySumCountByDayAndModelCode(queryDto);
        return ReportRecordCropMapper.INSTANCE.entityList2ViewDtoList(reportRecordCrops);
    }

    /**
     * 配套报工自动计算校验审核
     *
     * @param localDateList 日期列表
     * @return {@link String }
     */
    @PostMapping("/examineProcessByDateList")
    String examineProcessByDateList(@RequestBody List<LocalDate> localDateList) {
        return reportRecordCropService.examineProcessByDateList(localDateList);
    }

    /**
     * @param ids
     * @return
     */
    @PostMapping("/batchUpdateStatusEnd")
    public void batchUpdateStatusEnd(@RequestBody List<String> ids) {
        if (CollUtil.isEmpty(ids)) {
            return;
        }
        LocalDateTime now = LocalDateTime.now();
        List<List<String>> data = ListUtils.splitList(ids, 500);
        for (List<String> datum : data) {
            //不需要修改更新时间，只要更新上次工资系统状态
            reportRecordCropBiz.update(new LambdaUpdateWrapper<ReportRecordCrop>()
                    .in(ReportRecordCrop::getId, datum)
                    .set(ReportRecordCrop::getAuditStatus, YieldApproveStatus.END.getCode())
                    .set(ReportRecordCrop::getSyncTime, now));
        }
    }

    /**
     * 批量修改报工记录
     *
     * @param modifyDtos 修改dto
     * @return {@link List }<{@link ReportRecordCropViewDto }>
     */
    @PostMapping("/updateBatchById")
    public Boolean updateBatchById(@RequestBody List<ReportRecordCropModifyDto> modifyDtos) {
        List<ReportRecordCrop> recordCrops = ReportRecordCropMapper.INSTANCE.modifyDtoList2EntityList(modifyDtos);
        return reportRecordCropBiz.updateBatchById(recordCrops);
    }
}
