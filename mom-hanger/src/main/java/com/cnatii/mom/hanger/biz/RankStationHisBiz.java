package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.RankStationHis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.RankStationHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankStationHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankStationHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankStationHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位站位表-历史表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
public interface RankStationHisBiz extends IService<RankStationHis> {

        /**
         * 新增人机排位站位表-历史表信息
         *
         * @param addRankStationHisDto 新增人机排位站位表-历史表信息
         * @return 新增人机排位站位表-历史表信息
         */
        Boolean add(RankStationHisAddDto addRankStationHisDto);


        /**
         * 批量新增人机排位站位表-历史表信息
         *
         * @param addRankStationHisDtoList 批量新增人机排位站位表-历史表信息
         * @return 批量新增人机排位站位表-历史表信息
         */
        Boolean batchAdd(List<RankStationHisAddDto> addRankStationHisDtoList);


        /**
         * 更新人机排位站位表-历史表信息
         *
         * @param modifyRankStationHisDto 更新人机排位站位表-历史表信息
         * @return 更新人机排位站位表-历史表信息
         */
        Boolean update(RankStationHisModifyDto modifyRankStationHisDto);


        /**
         * 删除人机排位站位表-历史表信息
         *
         * @param id 人机排位站位表-历史表Id
         * @return 删除人机排位站位表-历史表信息
         */
        Boolean delete(String id);


        /**
         * 根据人机排位站位表-历史表ID查询人机排位站位表-历史表信息
         *
         * @param id 人机排位站位表-历史表ID
         * @return 根据人机排位站位表-历史表ID查询人机排位站位表-历史表信息
         */
    RankStationHis queryById(String id);


        /**
         * 根据条件查询人机排位站位表-历史表 信息
         *
         * @param queryRankStationHisDto 查询人机排位站位表-历史表dto
         * @return 人机排位站位表-历史表 信息
         */
    RankStationHis queryByModel(RankStationHisQueryDto queryRankStationHisDto);


        /**
         * 查询人机排位站位表-历史表列表（不分页）
         *
         * @param queryRankStationHisDto 查询人机排位站位表-历史表dto
         * @return 人机排位站位表-历史表列表
         */
        List<RankStationHis> queryList(RankStationHisQueryDto queryRankStationHisDto);


        /**
         * 分页查询人机排位站位表-历史表列表
         *
         * @param queryRankStationHisDto 查询人机排位站位表-历史表dto
         * @return 人机排位站位表-历史表列表
         */
        PageInfo<RankStationHisViewDto> queryRankStationHisPage(RankStationHisQueryDto queryRankStationHisDto);

        }
