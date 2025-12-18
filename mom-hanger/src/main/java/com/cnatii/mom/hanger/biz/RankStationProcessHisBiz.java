package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.RankStationProcessHis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.RankStationProcessHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationProcessHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationProcessHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationProcessHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位站位工序表-历史表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
public interface RankStationProcessHisBiz extends IService<RankStationProcessHis> {

        /**
         * 新增人机排位站位工序表-历史表信息
         *
         * @param addRankStationProcessHisDto 新增人机排位站位工序表-历史表信息
         * @return 新增人机排位站位工序表-历史表信息
         */
        Boolean add(RankStationProcessHisAddDto addRankStationProcessHisDto);


        /**
         * 批量新增人机排位站位工序表-历史表信息
         *
         * @param addRankStationProcessHisDtoList 批量新增人机排位站位工序表-历史表信息
         * @return 批量新增人机排位站位工序表-历史表信息
         */
        Boolean batchAdd(List<RankStationProcessHisAddDto> addRankStationProcessHisDtoList);


        /**
         * 更新人机排位站位工序表-历史表信息
         *
         * @param modifyRankStationProcessHisDto 更新人机排位站位工序表-历史表信息
         * @return 更新人机排位站位工序表-历史表信息
         */
        Boolean update(RankStationProcessHisModifyDto modifyRankStationProcessHisDto);


        /**
         * 删除人机排位站位工序表-历史表信息
         *
         * @param id 人机排位站位工序表-历史表Id
         * @return 删除人机排位站位工序表-历史表信息
         */
        Boolean delete(String id);


        /**
         * 根据人机排位站位工序表-历史表ID查询人机排位站位工序表-历史表信息
         *
         * @param id 人机排位站位工序表-历史表ID
         * @return 根据人机排位站位工序表-历史表ID查询人机排位站位工序表-历史表信息
         */
    RankStationProcessHis queryById(String id);


        /**
         * 根据条件查询人机排位站位工序表-历史表 信息
         *
         * @param queryRankStationProcessHisDto 查询人机排位站位工序表-历史表dto
         * @return 人机排位站位工序表-历史表 信息
         */
    RankStationProcessHis queryByModel(RankStationProcessHisQueryDto queryRankStationProcessHisDto);


        /**
         * 查询人机排位站位工序表-历史表列表（不分页）
         *
         * @param queryRankStationProcessHisDto 查询人机排位站位工序表-历史表dto
         * @return 人机排位站位工序表-历史表列表
         */
        List<RankStationProcessHis> queryList(RankStationProcessHisQueryDto queryRankStationProcessHisDto);


        /**
         * 分页查询人机排位站位工序表-历史表列表
         *
         * @param queryRankStationProcessHisDto 查询人机排位站位工序表-历史表dto
         * @return 人机排位站位工序表-历史表列表
         */
        PageInfo<RankStationProcessHisViewDto> queryRankStationProcessHisPage(RankStationProcessHisQueryDto queryRankStationProcessHisDto);

        }
