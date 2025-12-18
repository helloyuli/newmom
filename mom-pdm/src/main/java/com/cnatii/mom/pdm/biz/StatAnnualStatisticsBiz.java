package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.StatAnnualStatistics;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.StatAnnualStatisticsAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatAnnualStatisticsModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatAnnualStatisticsQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatAnnualStatisticsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 研发年度统计中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatAnnualStatisticsBiz extends IService<StatAnnualStatistics> {

        /**
         * 新增研发年度统计中间表信息
         *
         * @param addStatAnnualStatisticsDto 新增研发年度统计中间表信息
         * @return 新增研发年度统计中间表信息
         */
        Boolean add(StatAnnualStatisticsAddDto addStatAnnualStatisticsDto);


        /**
         * 批量新增研发年度统计中间表信息
         *
         * @param addStatAnnualStatisticsDtoList 批量新增研发年度统计中间表信息
         * @return 批量新增研发年度统计中间表信息
         */
        Boolean batchAdd(List<StatAnnualStatisticsAddDto> addStatAnnualStatisticsDtoList);


        /**
         * 更新研发年度统计中间表信息
         *
         * @param modifyStatAnnualStatisticsDto 更新研发年度统计中间表信息
         * @return 更新研发年度统计中间表信息
         */
        Boolean update(StatAnnualStatisticsModifyDto modifyStatAnnualStatisticsDto);


        /**
         * 删除研发年度统计中间表信息
         *
         * @param id 研发年度统计中间表Id
         * @return 删除研发年度统计中间表信息
         */
        Boolean delete(String id);


        /**
         * 根据研发年度统计中间表ID查询研发年度统计中间表信息
         *
         * @param id 研发年度统计中间表ID
         * @return 根据研发年度统计中间表ID查询研发年度统计中间表信息
         */
    StatAnnualStatistics queryById(String id);


        /**
         * 根据条件查询研发年度统计中间表 信息
         *
         * @param queryStatAnnualStatisticsDto 查询研发年度统计中间表dto
         * @return 研发年度统计中间表 信息
         */
    StatAnnualStatistics queryByModel(StatAnnualStatisticsQueryDto queryStatAnnualStatisticsDto);


        /**
         * 查询研发年度统计中间表列表（不分页）
         *
         * @param queryStatAnnualStatisticsDto 查询研发年度统计中间表dto
         * @return 研发年度统计中间表列表
         */
        List<StatAnnualStatistics> queryList(StatAnnualStatisticsQueryDto queryStatAnnualStatisticsDto);


        /**
         * 分页查询研发年度统计中间表列表
         *
         * @param queryStatAnnualStatisticsDto 查询研发年度统计中间表dto
         * @return 研发年度统计中间表列表
         */
        PageInfo<StatAnnualStatisticsViewDto> queryStatAnnualStatisticsPage(StatAnnualStatisticsQueryDto queryStatAnnualStatisticsDto);

        }
