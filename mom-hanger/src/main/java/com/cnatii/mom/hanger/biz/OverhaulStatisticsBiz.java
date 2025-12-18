package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.OverhaulStatistics;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.OverhaulStatisticsAddDto;
import com.cnatii.mom.common.hanger.dto.modify.OverhaulStatisticsModifyDto;
import com.cnatii.mom.common.hanger.dto.query.OverhaulStatisticsQueryDto;
import com.cnatii.mom.common.hanger.dto.view.OverhaulStatisticsViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 吊挂返修处理统计表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-19
 */
public interface OverhaulStatisticsBiz extends IService<OverhaulStatistics> {

        /**
         * 新增吊挂返修处理统计表信息
         *
         * @param addOverhaulStatisticsDto 新增吊挂返修处理统计表信息
         * @return 新增吊挂返修处理统计表信息
         */
        Boolean add(OverhaulStatisticsAddDto addOverhaulStatisticsDto);


        /**
         * 批量新增吊挂返修处理统计表信息
         *
         * @param addOverhaulStatisticsDtoList 批量新增吊挂返修处理统计表信息
         * @return 批量新增吊挂返修处理统计表信息
         */
        Boolean batchAdd(List<OverhaulStatisticsAddDto> addOverhaulStatisticsDtoList);


        /**
         * 更新吊挂返修处理统计表信息
         *
         * @param modifyOverhaulStatisticsDto 更新吊挂返修处理统计表信息
         * @return 更新吊挂返修处理统计表信息
         */
        Boolean update(OverhaulStatisticsModifyDto modifyOverhaulStatisticsDto);


        /**
         * 删除吊挂返修处理统计表信息
         *
         * @param id 吊挂返修处理统计表Id
         * @return 删除吊挂返修处理统计表信息
         */
        Boolean delete(String id);


        /**
         * 根据吊挂返修处理统计表ID查询吊挂返修处理统计表信息
         *
         * @param id 吊挂返修处理统计表ID
         * @return 根据吊挂返修处理统计表ID查询吊挂返修处理统计表信息
         */
    OverhaulStatistics queryById(String id);


        /**
         * 根据条件查询吊挂返修处理统计表 信息
         *
         * @param queryOverhaulStatisticsDto 查询吊挂返修处理统计表dto
         * @return 吊挂返修处理统计表 信息
         */
    OverhaulStatistics queryByModel(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto);


        /**
         * 查询吊挂返修处理统计表列表（不分页）
         *
         * @param queryOverhaulStatisticsDto 查询吊挂返修处理统计表dto
         * @return 吊挂返修处理统计表列表
         */
        List<OverhaulStatistics> queryList(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto);


        /**
         * 分页查询吊挂返修处理统计表列表
         *
         * @param queryOverhaulStatisticsDto 查询吊挂返修处理统计表dto
         * @return 吊挂返修处理统计表列表
         */
        PageInfo<OverhaulStatisticsViewDto> queryOverhaulStatisticsPage(OverhaulStatisticsQueryDto queryOverhaulStatisticsDto);

        }
