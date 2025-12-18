package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InstructFormRelation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InstructFormRelationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InstructFormRelationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InstructFormRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InstructFormRelationViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪床次报工记录表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-30
 */
public interface InstructFormRelationBiz extends IService<InstructFormRelation> {

        /**
         * 新增裁剪床次报工记录表信息
         *
         * @param addInstructFormRelationDto 新增裁剪床次报工记录表信息
         * @return 新增裁剪床次报工记录表信息
         */
        Boolean add(InstructFormRelationAddDto addInstructFormRelationDto);


        /**
         * 批量新增裁剪床次报工记录表信息
         *
         * @param addInstructFormRelationDtoList 批量新增裁剪床次报工记录表信息
         * @return 批量新增裁剪床次报工记录表信息
         */
        Boolean batchAdd(List<InstructFormRelationAddDto> addInstructFormRelationDtoList);


        /**
         * 更新裁剪床次报工记录表信息
         *
         * @param modifyInstructFormRelationDto 更新裁剪床次报工记录表信息
         * @return 更新裁剪床次报工记录表信息
         */
        Boolean update(InstructFormRelationModifyDto modifyInstructFormRelationDto);


        /**
         * 删除裁剪床次报工记录表信息
         *
         * @param id 裁剪床次报工记录表Id
         * @return 删除裁剪床次报工记录表信息
         */
        Boolean delete(String id);


        /**
         * 根据裁剪床次报工记录表ID查询裁剪床次报工记录表信息
         *
         * @param id 裁剪床次报工记录表ID
         * @return 根据裁剪床次报工记录表ID查询裁剪床次报工记录表信息
         */
    InstructFormRelation queryById(String id);


        /**
         * 根据条件查询裁剪床次报工记录表 信息
         *
         * @param queryInstructFormRelationDto 查询裁剪床次报工记录表dto
         * @return 裁剪床次报工记录表 信息
         */
    InstructFormRelation queryByModel(InstructFormRelationQueryDto queryInstructFormRelationDto);


        /**
         * 查询裁剪床次报工记录表列表（不分页）
         *
         * @param queryInstructFormRelationDto 查询裁剪床次报工记录表dto
         * @return 裁剪床次报工记录表列表
         */
        List<InstructFormRelation> queryList(InstructFormRelationQueryDto queryInstructFormRelationDto);


        /**
         * 分页查询裁剪床次报工记录表列表
         *
         * @param queryInstructFormRelationDto 查询裁剪床次报工记录表dto
         * @return 裁剪床次报工记录表列表
         */
        PageInfo<InstructFormRelationViewDto> queryInstructFormRelationPage(InstructFormRelationQueryDto queryInstructFormRelationDto);

        }
