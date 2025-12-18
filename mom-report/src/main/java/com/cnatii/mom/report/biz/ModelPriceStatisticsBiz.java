package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.ModelPriceStatistics;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.ModelPriceStatisticsAddDto;
import com.cnatii.mom.common.report.dto.modify.ModelPriceStatisticsModifyDto;
import com.cnatii.mom.common.report.dto.query.ModelPriceStatisticsQueryDto;
import com.cnatii.mom.common.report.dto.view.ModelPriceStatisticsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 货号工价统计表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface ModelPriceStatisticsBiz extends IService<ModelPriceStatistics> {

        /**
         * 新增货号工价统计表信息
         *
         * @param addModelPriceStatisticsDto 新增货号工价统计表信息
         * @return 新增货号工价统计表信息
         */
        Boolean add(ModelPriceStatisticsAddDto addModelPriceStatisticsDto);


        /**
         * 批量新增货号工价统计表信息
         *
         * @param addModelPriceStatisticsDtoList 批量新增货号工价统计表信息
         * @return 批量新增货号工价统计表信息
         */
        Boolean batchAdd(List<ModelPriceStatisticsAddDto> addModelPriceStatisticsDtoList);


        /**
         * 更新货号工价统计表信息
         *
         * @param modifyModelPriceStatisticsDto 更新货号工价统计表信息
         * @return 更新货号工价统计表信息
         */
        Boolean update(ModelPriceStatisticsModifyDto modifyModelPriceStatisticsDto);


        /**
         * 删除货号工价统计表信息
         *
         * @param id 货号工价统计表Id
         * @return 删除货号工价统计表信息
         */
        Boolean delete(String id);


        /**
         * 根据货号工价统计表ID查询货号工价统计表信息
         *
         * @param id 货号工价统计表ID
         * @return 根据货号工价统计表ID查询货号工价统计表信息
         */
    ModelPriceStatistics queryById(String id);


        /**
         * 根据条件查询货号工价统计表 信息
         *
         * @param queryModelPriceStatisticsDto 查询货号工价统计表dto
         * @return 货号工价统计表 信息
         */
    ModelPriceStatistics queryByModel(ModelPriceStatisticsQueryDto queryModelPriceStatisticsDto);


        /**
         * 查询货号工价统计表列表（不分页）
         *
         * @param queryModelPriceStatisticsDto 查询货号工价统计表dto
         * @return 货号工价统计表列表
         */
        List<ModelPriceStatistics> queryList(ModelPriceStatisticsQueryDto queryModelPriceStatisticsDto);


        /**
         * 分页查询货号工价统计表列表
         *
         * @param queryModelPriceStatisticsDto 查询货号工价统计表dto
         * @return 货号工价统计表列表
         */
        PageInfo<ModelPriceStatisticsViewDto> queryModelPriceStatisticsPage(ModelPriceStatisticsQueryDto queryModelPriceStatisticsDto);

        }
