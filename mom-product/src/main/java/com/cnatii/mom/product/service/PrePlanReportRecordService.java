package com.cnatii.mom.product.service;

import com.cnatii.mom.common.product.dto.add.PrePlanReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanReportRecordViewDto;
import com.cnatii.mom.product.vo.input.PrePlanReportRecordPostVo;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 报工记录表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
public interface PrePlanReportRecordService {


    /**
     * 添加报工记录
     *
     * @param addDto 添加dto
     */
    void add(PrePlanReportRecordAddDto addDto);

    /**
     * 批量创建
     *
     * @param postPrePlanReportRecordVoList post for plan report record 在 list 中
     * @author lifuhao
     * @date 2024/12/12 14:22:35
     */
    void batchCreate(List<PrePlanReportRecordPostVo> postPrePlanReportRecordVoList);

    /**
     * 批量生成报工记录表 (同安)
     * @param prePlanReportRecordModifyDtos 生成报工记录表dto
     * @return
     */
    Boolean taBatchAdd(List<PrePlanReportRecordModifyDto> prePlanReportRecordModifyDtos);

    /**
     * 分页查询报工记录表列表 (同安)
     * @param queryPrePlanReportRecordDto
     * @return
     */
    PageInfo<PrePlanReportRecordViewDto> taQueryPage(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto);
}
