package com.cnatii.mom.hanger.biz;

import com.cnatii.mom.hanger.entity.RankProcessHis;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.hanger.dto.add.RankProcessHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.RankProcessHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.RankProcessHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.RankProcessHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人机排位工序表-历史表 服务类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
public interface RankProcessHisBiz extends IService<RankProcessHis> {

        /**
         * 新增人机排位工序表-历史表信息
         *
         * @param addRankProcessHisDto 新增人机排位工序表-历史表信息
         * @return 新增人机排位工序表-历史表信息
         */
        Boolean add(RankProcessHisAddDto addRankProcessHisDto);


        /**
         * 批量新增人机排位工序表-历史表信息
         *
         * @param addRankProcessHisDtoList 批量新增人机排位工序表-历史表信息
         * @return 批量新增人机排位工序表-历史表信息
         */
        Boolean batchAdd(List<RankProcessHisAddDto> addRankProcessHisDtoList);


        /**
         * 更新人机排位工序表-历史表信息
         *
         * @param modifyRankProcessHisDto 更新人机排位工序表-历史表信息
         * @return 更新人机排位工序表-历史表信息
         */
        Boolean update(RankProcessHisModifyDto modifyRankProcessHisDto);


        /**
         * 删除人机排位工序表-历史表信息
         *
         * @param id 人机排位工序表-历史表Id
         * @return 删除人机排位工序表-历史表信息
         */
        Boolean delete(String id);


        /**
         * 根据人机排位工序表-历史表ID查询人机排位工序表-历史表信息
         *
         * @param id 人机排位工序表-历史表ID
         * @return 根据人机排位工序表-历史表ID查询人机排位工序表-历史表信息
         */
    RankProcessHis queryById(String id);


        /**
         * 根据条件查询人机排位工序表-历史表 信息
         *
         * @param queryRankProcessHisDto 查询人机排位工序表-历史表dto
         * @return 人机排位工序表-历史表 信息
         */
    RankProcessHis queryByModel(RankProcessHisQueryDto queryRankProcessHisDto);


        /**
         * 查询人机排位工序表-历史表列表（不分页）
         *
         * @param queryRankProcessHisDto 查询人机排位工序表-历史表dto
         * @return 人机排位工序表-历史表列表
         */
        List<RankProcessHis> queryList(RankProcessHisQueryDto queryRankProcessHisDto);


        /**
         * 分页查询人机排位工序表-历史表列表
         *
         * @param queryRankProcessHisDto 查询人机排位工序表-历史表dto
         * @return 人机排位工序表-历史表列表
         */
        PageInfo<RankProcessHisViewDto> queryRankProcessHisPage(RankProcessHisQueryDto queryRankProcessHisDto);

        }
