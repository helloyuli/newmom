package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.StatOrderStageProgress;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.StatOrderStageProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatOrderStageProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatOrderStageProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatOrderStageProgressViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 订单阶段进度中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatOrderStageProgressBiz extends IService<StatOrderStageProgress> {

        /**
         * 新增订单阶段进度中间表信息
         *
         * @param addStatOrderStageProgressDto 新增订单阶段进度中间表信息
         * @return 新增订单阶段进度中间表信息
         */
        Boolean add(StatOrderStageProgressAddDto addStatOrderStageProgressDto);


        /**
         * 批量新增订单阶段进度中间表信息
         *
         * @param addStatOrderStageProgressDtoList 批量新增订单阶段进度中间表信息
         * @return 批量新增订单阶段进度中间表信息
         */
        Boolean batchAdd(List<StatOrderStageProgressAddDto> addStatOrderStageProgressDtoList);


        /**
         * 更新订单阶段进度中间表信息
         *
         * @param modifyStatOrderStageProgressDto 更新订单阶段进度中间表信息
         * @return 更新订单阶段进度中间表信息
         */
        Boolean update(StatOrderStageProgressModifyDto modifyStatOrderStageProgressDto);


        /**
         * 删除订单阶段进度中间表信息
         *
         * @param id 订单阶段进度中间表Id
         * @return 删除订单阶段进度中间表信息
         */
        Boolean delete(String id);


        /**
         * 根据订单阶段进度中间表ID查询订单阶段进度中间表信息
         *
         * @param id 订单阶段进度中间表ID
         * @return 根据订单阶段进度中间表ID查询订单阶段进度中间表信息
         */
    StatOrderStageProgress queryById(String id);


        /**
         * 根据条件查询订单阶段进度中间表 信息
         *
         * @param queryStatOrderStageProgressDto 查询订单阶段进度中间表dto
         * @return 订单阶段进度中间表 信息
         */
    StatOrderStageProgress queryByModel(StatOrderStageProgressQueryDto queryStatOrderStageProgressDto);


        /**
         * 查询订单阶段进度中间表列表（不分页）
         *
         * @param queryStatOrderStageProgressDto 查询订单阶段进度中间表dto
         * @return 订单阶段进度中间表列表
         */
        List<StatOrderStageProgress> queryList(StatOrderStageProgressQueryDto queryStatOrderStageProgressDto);


        /**
         * 分页查询订单阶段进度中间表列表
         *
         * @param queryStatOrderStageProgressDto 查询订单阶段进度中间表dto
         * @return 订单阶段进度中间表列表
         */
        PageInfo<StatOrderStageProgressViewDto> queryStatOrderStageProgressPage(StatOrderStageProgressQueryDto queryStatOrderStageProgressDto);

        }
