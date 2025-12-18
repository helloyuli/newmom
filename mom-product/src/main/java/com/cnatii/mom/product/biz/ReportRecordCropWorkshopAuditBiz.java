package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ReportRecordCropWorkshopAudit;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ReportRecordCropWorkshopAuditAddDto;
import com.cnatii.mom.common.product.dto.modify.ReportRecordCropWorkshopAuditModifyDto;
import com.cnatii.mom.common.product.dto.query.ReportRecordCropWorkshopAuditQueryDto;
import com.cnatii.mom.common.product.dto.view.ReportRecordCropWorkshopAuditViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 配套报工审核表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
public interface ReportRecordCropWorkshopAuditBiz extends IService<ReportRecordCropWorkshopAudit> {

    /**
     * 新增配套报工审核表信息
     *
     * @param addReportRecordCropWorkshopAuditDto 新增配套报工审核表信息
     * @return 新增配套报工审核表信息
     */
    Boolean add(ReportRecordCropWorkshopAuditAddDto addReportRecordCropWorkshopAuditDto);


    /**
     * 批量新增配套报工审核表信息
     *
     * @param addReportRecordCropWorkshopAuditDtoList 批量新增配套报工审核表信息
     * @return 批量新增配套报工审核表信息
     */
    Boolean batchAdd(List<ReportRecordCropWorkshopAuditAddDto> addReportRecordCropWorkshopAuditDtoList);


    /**
     * 更新配套报工审核表信息
     *
     * @param modifyReportRecordCropWorkshopAuditDto 更新配套报工审核表信息
     * @return 更新配套报工审核表信息
     */
    Boolean update(ReportRecordCropWorkshopAuditModifyDto modifyReportRecordCropWorkshopAuditDto);


    /**
     * 删除配套报工审核表信息
     *
     * @param id 配套报工审核表Id
     * @return 删除配套报工审核表信息
     */
    Boolean delete(String id);


    /**
     * 根据配套报工审核表ID查询配套报工审核表信息
     *
     * @param id 配套报工审核表ID
     * @return 根据配套报工审核表ID查询配套报工审核表信息
     */
    ReportRecordCropWorkshopAudit queryById(String id);


    /**
     * 根据条件查询配套报工审核表 信息
     *
     * @param queryReportRecordCropWorkshopAuditDto 查询配套报工审核表dto
     * @return 配套报工审核表 信息
     */
    ReportRecordCropWorkshopAudit queryByModel(ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto);


    /**
     * 查询配套报工审核表列表（不分页）
     *
     * @param queryReportRecordCropWorkshopAuditDto 查询配套报工审核表dto
     * @return 配套报工审核表列表
     */
    List<ReportRecordCropWorkshopAudit> queryList(ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto);


    /**
     * 分页查询配套报工审核表列表
     *
     * @param queryReportRecordCropWorkshopAuditDto 查询配套报工审核表dto
     * @return 配套报工审核表列表
     */
    PageInfo<ReportRecordCropWorkshopAuditViewDto> queryReportRecordCropWorkshopAuditPage(ReportRecordCropWorkshopAuditQueryDto queryReportRecordCropWorkshopAuditDto);

}
