package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SeamingReportUserSummaryHoursWages;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryHoursWagesAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryHoursWagesModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryHoursWagesQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryHoursWagesViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 缝制报工用户特殊工时表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
public interface SeamingReportUserSummaryHoursWagesBiz extends IService<SeamingReportUserSummaryHoursWages> {

    /**
     * 新增缝制报工用户特殊工时表信息
     *
     * @param addSeamingReportUserSummaryHoursWagesDto 新增缝制报工用户特殊工时表信息
     * @return 新增缝制报工用户特殊工时表信息
     */
    Boolean add(SeamingReportUserSummaryHoursWagesAddDto addSeamingReportUserSummaryHoursWagesDto);


    /**
     * 批量新增缝制报工用户特殊工时表信息
     *
     * @param addSeamingReportUserSummaryHoursWagesDtoList 批量新增缝制报工用户特殊工时表信息
     * @return 批量新增缝制报工用户特殊工时表信息
     */
    Boolean batchAdd(List<SeamingReportUserSummaryHoursWagesAddDto> addSeamingReportUserSummaryHoursWagesDtoList);


    /**
     * 更新缝制报工用户特殊工时表信息
     *
     * @param modifySeamingReportUserSummaryHoursWagesDto 更新缝制报工用户特殊工时表信息
     * @return 更新缝制报工用户特殊工时表信息
     */
    Boolean update(SeamingReportUserSummaryHoursWagesModifyDto modifySeamingReportUserSummaryHoursWagesDto);


    /**
     * 删除缝制报工用户特殊工时表信息
     *
     * @param id 缝制报工用户特殊工时表Id
     * @return 删除缝制报工用户特殊工时表信息
     */
    Boolean delete(String id);


    /**
     * 根据缝制报工用户特殊工时表ID查询缝制报工用户特殊工时表信息
     *
     * @param id 缝制报工用户特殊工时表ID
     * @return 根据缝制报工用户特殊工时表ID查询缝制报工用户特殊工时表信息
     */
    SeamingReportUserSummaryHoursWages queryById(String id);


    /**
     * 根据条件查询缝制报工用户特殊工时表 信息
     *
     * @param querySeamingReportUserSummaryHoursWagesDto 查询缝制报工用户特殊工时表dto
     * @return 缝制报工用户特殊工时表 信息
     */
    SeamingReportUserSummaryHoursWages queryByModel(SeamingReportUserSummaryHoursWagesQueryDto querySeamingReportUserSummaryHoursWagesDto);


    /**
     * 查询缝制报工用户特殊工时表列表（不分页）
     *
     * @param querySeamingReportUserSummaryHoursWagesDto 查询缝制报工用户特殊工时表dto
     * @return 缝制报工用户特殊工时表列表
     */
    List<SeamingReportUserSummaryHoursWages> queryList(SeamingReportUserSummaryHoursWagesQueryDto querySeamingReportUserSummaryHoursWagesDto);


    /**
     * 分页查询缝制报工用户特殊工时表列表
     *
     * @param querySeamingReportUserSummaryHoursWagesDto 查询缝制报工用户特殊工时表dto
     * @return 缝制报工用户特殊工时表列表
     */
    PageInfo<SeamingReportUserSummaryHoursWagesViewDto> querySeamingReportUserSummaryHoursWagesPage(SeamingReportUserSummaryHoursWagesQueryDto querySeamingReportUserSummaryHoursWagesDto);

}
