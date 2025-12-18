package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanMeetingWorkshop;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingWorkshopAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingWorkshopModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingWorkshopQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingWorkshopViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author WangY
 * @since 2025-03-24
 */
public interface PrePlanMeetingWorkshopBiz extends IService<PrePlanMeetingWorkshop> {

        /**
         * 新增信息
         *
         * @param addPrePlanMeetingWorkshopDto 新增信息
         * @return 新增信息
         */
        Boolean add(PrePlanMeetingWorkshopAddDto addPrePlanMeetingWorkshopDto);


        /**
         * 批量新增信息
         *
         * @param addPrePlanMeetingWorkshopDtoList 批量新增信息
         * @return 批量新增信息
         */
        Boolean batchAdd(List<PrePlanMeetingWorkshopAddDto> addPrePlanMeetingWorkshopDtoList);


        /**
         * 更新信息
         *
         * @param modifyPrePlanMeetingWorkshopDto 更新信息
         * @return 更新信息
         */
        Boolean update(PrePlanMeetingWorkshopModifyDto modifyPrePlanMeetingWorkshopDto);


        /**
         * 删除信息
         *
         * @param id Id
         * @return 删除信息
         */
        Boolean delete(String id);


        /**
         * 根据ID查询信息
         *
         * @param id ID
         * @return 根据ID查询信息
         */
    PrePlanMeetingWorkshop queryById(String id);


        /**
         * 根据条件查询 信息
         *
         * @param queryPrePlanMeetingWorkshopDto 查询dto
         * @return  信息
         */
    PrePlanMeetingWorkshop queryByModel(PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto);


        /**
         * 查询列表（不分页）
         *
         * @param queryPrePlanMeetingWorkshopDto 查询dto
         * @return 列表
         */
        List<PrePlanMeetingWorkshop> queryList(PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto);


        /**
         * 分页查询列表
         *
         * @param queryPrePlanMeetingWorkshopDto 查询dto
         * @return 列表
         */
        PageInfo<PrePlanMeetingWorkshopViewDto> queryPrePlanMeetingWorkshopPage(PrePlanMeetingWorkshopQueryDto queryPrePlanMeetingWorkshopDto);

        }
