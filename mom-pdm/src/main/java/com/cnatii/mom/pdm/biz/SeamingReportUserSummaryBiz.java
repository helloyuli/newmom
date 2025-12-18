package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SeamingReportUserSummary;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportUserSummaryAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportUserSummaryModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportUserSummaryQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportUserSummaryViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 缝制报工用户汇总表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
public interface SeamingReportUserSummaryBiz extends IService<SeamingReportUserSummary> {

    /**
     * 新增缝制报工用户汇总表信息
     *
     * @param addSeamingReportUserSummaryDto 新增缝制报工用户汇总表信息
     * @return 新增缝制报工用户汇总表信息
     */
    Boolean add(SeamingReportUserSummaryAddDto addSeamingReportUserSummaryDto);


    /**
     * 批量新增缝制报工用户汇总表信息
     *
     * @param addSeamingReportUserSummaryDtoList 批量新增缝制报工用户汇总表信息
     * @return 批量新增缝制报工用户汇总表信息
     */
    Boolean batchAdd(List<SeamingReportUserSummaryAddDto> addSeamingReportUserSummaryDtoList);


    /**
     * 更新缝制报工用户汇总表信息
     *
     * @param modifySeamingReportUserSummaryDto 更新缝制报工用户汇总表信息
     * @return 更新缝制报工用户汇总表信息
     */
    Boolean update(SeamingReportUserSummaryModifyDto modifySeamingReportUserSummaryDto);


    /**
     * 删除缝制报工用户汇总表信息
     *
     * @param id 缝制报工用户汇总表Id
     * @return 删除缝制报工用户汇总表信息
     */
    Boolean delete(String id);


    /**
     * 根据缝制报工用户汇总表ID查询缝制报工用户汇总表信息
     *
     * @param id 缝制报工用户汇总表ID
     * @return 根据缝制报工用户汇总表ID查询缝制报工用户汇总表信息
     */
    SeamingReportUserSummary queryById(String id);


    /**
     * 根据条件查询缝制报工用户汇总表 信息
     *
     * @param querySeamingReportUserSummaryDto 查询缝制报工用户汇总表dto
     * @return 缝制报工用户汇总表 信息
     */
    SeamingReportUserSummary queryByModel(SeamingReportUserSummaryQueryDto querySeamingReportUserSummaryDto);


    /**
     * 查询缝制报工用户汇总表列表（不分页）
     *
     * @param querySeamingReportUserSummaryDto 查询缝制报工用户汇总表dto
     * @return 缝制报工用户汇总表列表
     */
    List<SeamingReportUserSummary> queryList(SeamingReportUserSummaryQueryDto querySeamingReportUserSummaryDto);


    /**
     * 分页查询缝制报工用户汇总表列表
     *
     * @param querySeamingReportUserSummaryDto 查询缝制报工用户汇总表dto
     * @return 缝制报工用户汇总表列表
     */
    PageInfo<SeamingReportUserSummaryViewDto> querySeamingReportUserSummaryPage(SeamingReportUserSummaryQueryDto querySeamingReportUserSummaryDto);

}
