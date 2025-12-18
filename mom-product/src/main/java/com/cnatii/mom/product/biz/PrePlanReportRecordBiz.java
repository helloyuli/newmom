package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanReportRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanReportRecordAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanReportRecordModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanReportRecordQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanReportRecordViewDto;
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
public interface PrePlanReportRecordBiz extends IService<PrePlanReportRecord> {

    /**
     * 新增报工记录表信息
     *
     * @param addPrePlanReportRecordDto 新增报工记录表信息
     * @return 新增报工记录表信息
     */
    Boolean add(PrePlanReportRecordAddDto addPrePlanReportRecordDto);


    /**
     * 批量新增报工记录表信息
     *
     * @param addPrePlanReportRecordDtoList 批量新增报工记录表信息
     * @return 批量新增报工记录表信息
     */
    Boolean batchAdd(List<PrePlanReportRecordAddDto> addPrePlanReportRecordDtoList);


    /**
     * 更新报工记录表信息
     *
     * @param modifyPrePlanReportRecordDto 更新报工记录表信息
     * @return 更新报工记录表信息
     */
    Boolean update(PrePlanReportRecordModifyDto modifyPrePlanReportRecordDto);


    /**
     * 删除报工记录表信息
     *
     * @param id 报工记录表Id
     * @return 删除报工记录表信息
     */
    Boolean delete(String id);


    /**
     * 根据报工记录表ID查询报工记录表信息
     *
     * @param id 报工记录表ID
     * @return 根据报工记录表ID查询报工记录表信息
     */
    PrePlanReportRecord queryById(String id);


    /**
     * 根据条件查询报工记录表 信息
     *
     * @param queryPrePlanReportRecordDto 查询报工记录表dto
     * @return 报工记录表 信息
     */
    PrePlanReportRecord queryByModel(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto);


    /**
     * 查询报工记录表列表（不分页）
     *
     * @param queryPrePlanReportRecordDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    List<PrePlanReportRecord> queryList(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto);


    /**
     * 分页查询报工记录表列表
     *
     * @param queryPrePlanReportRecordDto 查询报工记录表dto
     * @return 报工记录表列表
     */
    PageInfo<PrePlanReportRecordViewDto> queryPrePlanReportRecordPage(PrePlanReportRecordQueryDto queryPrePlanReportRecordDto);

}
