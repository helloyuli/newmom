package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.PrePlanMeetingDept;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.PrePlanMeetingDeptAddDto;
import com.cnatii.mom.common.product.dto.modify.PrePlanMeetingDeptModifyDto;
import com.cnatii.mom.common.product.dto.query.PrePlanMeetingDeptQueryDto;
import com.cnatii.mom.common.product.dto.view.PrePlanMeetingDeptViewDto;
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
public interface PrePlanMeetingDeptBiz extends IService<PrePlanMeetingDept> {

        /**
         * 新增信息
         *
         * @param addPrePlanMeetingDeptDto 新增信息
         * @return 新增信息
         */
        Boolean add(PrePlanMeetingDeptAddDto addPrePlanMeetingDeptDto);


        /**
         * 批量新增信息
         *
         * @param addPrePlanMeetingDeptDtoList 批量新增信息
         * @return 批量新增信息
         */
        Boolean batchAdd(List<PrePlanMeetingDeptAddDto> addPrePlanMeetingDeptDtoList);


        /**
         * 更新信息
         *
         * @param modifyPrePlanMeetingDeptDto 更新信息
         * @return 更新信息
         */
        Boolean update(PrePlanMeetingDeptModifyDto modifyPrePlanMeetingDeptDto);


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
    PrePlanMeetingDept queryById(String id);


        /**
         * 根据条件查询 信息
         *
         * @param queryPrePlanMeetingDeptDto 查询dto
         * @return  信息
         */
    PrePlanMeetingDept queryByModel(PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto);


        /**
         * 查询列表（不分页）
         *
         * @param queryPrePlanMeetingDeptDto 查询dto
         * @return 列表
         */
        List<PrePlanMeetingDept> queryList(PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto);


        /**
         * 分页查询列表
         *
         * @param queryPrePlanMeetingDeptDto 查询dto
         * @return 列表
         */
        PageInfo<PrePlanMeetingDeptViewDto> queryPrePlanMeetingDeptPage(PrePlanMeetingDeptQueryDto queryPrePlanMeetingDeptDto);

        }
