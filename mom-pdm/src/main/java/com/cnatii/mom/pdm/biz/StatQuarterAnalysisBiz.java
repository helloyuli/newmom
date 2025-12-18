package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.StatQuarterAnalysis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.StatQuarterAnalysisAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatQuarterAnalysisModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatQuarterAnalysisQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatQuarterAnalysisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 季度数据分析中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatQuarterAnalysisBiz extends IService<StatQuarterAnalysis> {

        /**
         * 新增季度数据分析中间表信息
         *
         * @param addStatQuarterAnalysisDto 新增季度数据分析中间表信息
         * @return 新增季度数据分析中间表信息
         */
        Boolean add(StatQuarterAnalysisAddDto addStatQuarterAnalysisDto);


        /**
         * 批量新增季度数据分析中间表信息
         *
         * @param addStatQuarterAnalysisDtoList 批量新增季度数据分析中间表信息
         * @return 批量新增季度数据分析中间表信息
         */
        Boolean batchAdd(List<StatQuarterAnalysisAddDto> addStatQuarterAnalysisDtoList);


        /**
         * 更新季度数据分析中间表信息
         *
         * @param modifyStatQuarterAnalysisDto 更新季度数据分析中间表信息
         * @return 更新季度数据分析中间表信息
         */
        Boolean update(StatQuarterAnalysisModifyDto modifyStatQuarterAnalysisDto);


        /**
         * 删除季度数据分析中间表信息
         *
         * @param id 季度数据分析中间表Id
         * @return 删除季度数据分析中间表信息
         */
        Boolean delete(String id);


        /**
         * 根据季度数据分析中间表ID查询季度数据分析中间表信息
         *
         * @param id 季度数据分析中间表ID
         * @return 根据季度数据分析中间表ID查询季度数据分析中间表信息
         */
    StatQuarterAnalysis queryById(String id);


        /**
         * 根据条件查询季度数据分析中间表 信息
         *
         * @param queryStatQuarterAnalysisDto 查询季度数据分析中间表dto
         * @return 季度数据分析中间表 信息
         */
    StatQuarterAnalysis queryByModel(StatQuarterAnalysisQueryDto queryStatQuarterAnalysisDto);


        /**
         * 查询季度数据分析中间表列表（不分页）
         *
         * @param queryStatQuarterAnalysisDto 查询季度数据分析中间表dto
         * @return 季度数据分析中间表列表
         */
        List<StatQuarterAnalysis> queryList(StatQuarterAnalysisQueryDto queryStatQuarterAnalysisDto);


        /**
         * 分页查询季度数据分析中间表列表
         *
         * @param queryStatQuarterAnalysisDto 查询季度数据分析中间表dto
         * @return 季度数据分析中间表列表
         */
        PageInfo<StatQuarterAnalysisViewDto> queryStatQuarterAnalysisPage(StatQuarterAnalysisQueryDto queryStatQuarterAnalysisDto);

        }
