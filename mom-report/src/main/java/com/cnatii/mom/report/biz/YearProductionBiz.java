package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.YearProduction;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.YearProductionAddDto;
import com.cnatii.mom.common.report.dto.modify.YearProductionModifyDto;
import com.cnatii.mom.common.report.dto.query.YearProductionQueryDto;
import com.cnatii.mom.common.report.dto.view.YearProductionViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author sxm
 * @since 2024-04-19
 */
public interface YearProductionBiz extends IService<YearProduction> {

    /**
     * 新增信息
     *
     * @param addYearProductionDto 新增信息
     * @return 新增信息
     */
    Boolean add(YearProductionAddDto addYearProductionDto);


    /**
     * 批量新增信息
     *
     * @param addYearProductionDtoList 批量新增信息
     * @return 批量新增信息
     */
    Boolean batchAdd(List<YearProductionAddDto> addYearProductionDtoList);


    /**
     * 更新信息
     *
     * @param modifyYearProductionDto 更新信息
     * @return 更新信息
     */
    Boolean update(YearProductionModifyDto modifyYearProductionDto);


    /**
     * 删除信息
     *
     * @param id Id
     * @return 删除信息
     */
    Boolean delete(String id);


    /**
     * 根据ID查询信息
     *
     * @param id ID
     * @return 根据ID查询信息
     */
    YearProduction queryById(String id);


    /**
     * 根据条件查询 信息
     *
     * @param queryYearProductionDto 查询dto
     * @return 信息
     */
    YearProduction queryByModel(YearProductionQueryDto queryYearProductionDto);


    /**
     * 查询列表（不分页）
     *
     * @param queryYearProductionDto 查询dto
     * @return 列表
     */
    List<YearProduction> queryList(YearProductionQueryDto queryYearProductionDto);


    /**
     * 分页查询列表
     *
     * @param queryYearProductionDto 查询dto
     * @return 列表
     */
    PageInfo<YearProductionViewDto> queryYearProductionPage(YearProductionQueryDto queryYearProductionDto);

}
