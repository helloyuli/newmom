package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.SeamingReport;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 缝制报工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface SeamingReportBiz extends IService<SeamingReport> {

    /**
     * 新增缝制报工表信息
     *
     * @param addSeamingReportDto 新增缝制报工表信息
     * @return 新增缝制报工表信息
     */
    Boolean add(SeamingReportAddDto addSeamingReportDto);


    /**
     * 批量新增缝制报工表信息
     *
     * @param addSeamingReportDtoList 批量新增缝制报工表信息
     * @return 批量新增缝制报工表信息
     */
    Boolean batchAdd(List<SeamingReportAddDto> addSeamingReportDtoList);


    /**
     * 更新缝制报工表信息
     *
     * @param modifySeamingReportDto 更新缝制报工表信息
     * @return 更新缝制报工表信息
     */
    Boolean update(SeamingReportModifyDto modifySeamingReportDto);


    /**
     * 删除缝制报工表信息
     *
     * @param id 缝制报工表Id
     * @return 删除缝制报工表信息
     */
    Boolean delete(String id);


    /**
     * 根据缝制报工表ID查询缝制报工表信息
     *
     * @param id 缝制报工表ID
     * @return 根据缝制报工表ID查询缝制报工表信息
     */
    SeamingReport queryById(String id);


    /**
     * 根据条件查询缝制报工表 信息
     *
     * @param querySeamingReportDto 查询缝制报工表dto
     * @return 缝制报工表 信息
     */
    SeamingReport queryByModel(SeamingReportQueryDto querySeamingReportDto);


    /**
     * 查询缝制报工表列表（不分页）
     *
     * @param querySeamingReportDto 查询缝制报工表dto
     * @return 缝制报工表列表
     */
    List<SeamingReport> queryList(SeamingReportQueryDto querySeamingReportDto);


    /**
     * 分页查询缝制报工表列表
     *
     * @param querySeamingReportDto 查询缝制报工表dto
     * @return 缝制报工表列表
     */
    PageInfo<SeamingReportViewDto> querySeamingReportPage(SeamingReportQueryDto querySeamingReportDto);

}
