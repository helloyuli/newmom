package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.StatSewingProgress;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.StatSewingProgressAddDto;
import com.cnatii.mom.common.pdm.dto.modify.StatSewingProgressModifyDto;
import com.cnatii.mom.common.pdm.dto.query.StatSewingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.StatSewingProgressViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 缝制进度中间表 服务类
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
public interface StatSewingProgressBiz extends IService<StatSewingProgress> {

        /**
         * 新增缝制进度中间表信息
         *
         * @param addStatSewingProgressDto 新增缝制进度中间表信息
         * @return 新增缝制进度中间表信息
         */
        Boolean add(StatSewingProgressAddDto addStatSewingProgressDto);


        /**
         * 批量新增缝制进度中间表信息
         *
         * @param addStatSewingProgressDtoList 批量新增缝制进度中间表信息
         * @return 批量新增缝制进度中间表信息
         */
        Boolean batchAdd(List<StatSewingProgressAddDto> addStatSewingProgressDtoList);


        /**
         * 更新缝制进度中间表信息
         *
         * @param modifyStatSewingProgressDto 更新缝制进度中间表信息
         * @return 更新缝制进度中间表信息
         */
        Boolean update(StatSewingProgressModifyDto modifyStatSewingProgressDto);


        /**
         * 删除缝制进度中间表信息
         *
         * @param id 缝制进度中间表Id
         * @return 删除缝制进度中间表信息
         */
        Boolean delete(String id);


        /**
         * 根据缝制进度中间表ID查询缝制进度中间表信息
         *
         * @param id 缝制进度中间表ID
         * @return 根据缝制进度中间表ID查询缝制进度中间表信息
         */
    StatSewingProgress queryById(String id);


        /**
         * 根据条件查询缝制进度中间表 信息
         *
         * @param queryStatSewingProgressDto 查询缝制进度中间表dto
         * @return 缝制进度中间表 信息
         */
    StatSewingProgress queryByModel(StatSewingProgressQueryDto queryStatSewingProgressDto);


        /**
         * 查询缝制进度中间表列表（不分页）
         *
         * @param queryStatSewingProgressDto 查询缝制进度中间表dto
         * @return 缝制进度中间表列表
         */
        List<StatSewingProgress> queryList(StatSewingProgressQueryDto queryStatSewingProgressDto);


        /**
         * 分页查询缝制进度中间表列表
         *
         * @param queryStatSewingProgressDto 查询缝制进度中间表dto
         * @return 缝制进度中间表列表
         */
        PageInfo<StatSewingProgressViewDto> queryStatSewingProgressPage(StatSewingProgressQueryDto queryStatSewingProgressDto);

        }
