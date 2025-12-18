package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.RankHis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.RankHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位主表-历史表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
public interface RankHisBiz extends IService<RankHis> {

        /**
         * 新增人机排位主表-历史表信息
         *
         * @param addRankHisDto 新增人机排位主表-历史表信息
         * @return 新增人机排位主表-历史表信息
         */
        Boolean add(RankHisAddDto addRankHisDto);


        /**
         * 批量新增人机排位主表-历史表信息
         *
         * @param addRankHisDtoList 批量新增人机排位主表-历史表信息
         * @return 批量新增人机排位主表-历史表信息
         */
        Boolean batchAdd(List<RankHisAddDto> addRankHisDtoList);


        /**
         * 更新人机排位主表-历史表信息
         *
         * @param modifyRankHisDto 更新人机排位主表-历史表信息
         * @return 更新人机排位主表-历史表信息
         */
        Boolean update(RankHisModifyDto modifyRankHisDto);


        /**
         * 删除人机排位主表-历史表信息
         *
         * @param id 人机排位主表-历史表Id
         * @return 删除人机排位主表-历史表信息
         */
        Boolean delete(String id);


        /**
         * 根据人机排位主表-历史表ID查询人机排位主表-历史表信息
         *
         * @param id 人机排位主表-历史表ID
         * @return 根据人机排位主表-历史表ID查询人机排位主表-历史表信息
         */
    RankHis queryById(String id);


        /**
         * 根据条件查询人机排位主表-历史表 信息
         *
         * @param queryRankHisDto 查询人机排位主表-历史表dto
         * @return 人机排位主表-历史表 信息
         */
    RankHis queryByModel(RankHisQueryDto queryRankHisDto);


        /**
         * 查询人机排位主表-历史表列表（不分页）
         *
         * @param queryRankHisDto 查询人机排位主表-历史表dto
         * @return 人机排位主表-历史表列表
         */
        List<RankHis> queryList(RankHisQueryDto queryRankHisDto);


        /**
         * 分页查询人机排位主表-历史表列表
         *
         * @param queryRankHisDto 查询人机排位主表-历史表dto
         * @return 人机排位主表-历史表列表
         */
        PageInfo<RankHisViewDto> queryRankHisPage(RankHisQueryDto queryRankHisDto);

        }
