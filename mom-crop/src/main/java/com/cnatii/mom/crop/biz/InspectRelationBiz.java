package com.cnatii.mom.crop.biz;

import com.cnatii.mom.crop.entity.InspectRelation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.crop.dto.add.InspectRelationAddDto;
import com.cnatii.mom.common.crop.dto.modify.InspectRelationModifyDto;
import com.cnatii.mom.common.crop.dto.query.InspectRelationQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectRelationViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 裁剪检验关联表 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
public interface InspectRelationBiz extends IService<InspectRelation> {

        /**
         * 新增裁剪检验关联表信息
         *
         * @param addInspectRelationDto 新增裁剪检验关联表信息
         * @return 新增裁剪检验关联表信息
         */
        Boolean add(InspectRelationAddDto addInspectRelationDto);


        /**
         * 批量新增裁剪检验关联表信息
         *
         * @param addInspectRelationDtoList 批量新增裁剪检验关联表信息
         * @return 批量新增裁剪检验关联表信息
         */
        Boolean batchAdd(List<InspectRelationAddDto> addInspectRelationDtoList);


        /**
         * 更新裁剪检验关联表信息
         *
         * @param modifyInspectRelationDto 更新裁剪检验关联表信息
         * @return 更新裁剪检验关联表信息
         */
        Boolean update(InspectRelationModifyDto modifyInspectRelationDto);


        /**
         * 删除裁剪检验关联表信息
         *
         * @param id 裁剪检验关联表Id
         * @return 删除裁剪检验关联表信息
         */
        Boolean delete(String id);


        /**
         * 根据裁剪检验关联表ID查询裁剪检验关联表信息
         *
         * @param id 裁剪检验关联表ID
         * @return 根据裁剪检验关联表ID查询裁剪检验关联表信息
         */
    InspectRelation queryById(String id);


        /**
         * 根据条件查询裁剪检验关联表 信息
         *
         * @param queryInspectRelationDto 查询裁剪检验关联表dto
         * @return 裁剪检验关联表 信息
         */
    InspectRelation queryByModel(InspectRelationQueryDto queryInspectRelationDto);


        /**
         * 查询裁剪检验关联表列表（不分页）
         *
         * @param queryInspectRelationDto 查询裁剪检验关联表dto
         * @return 裁剪检验关联表列表
         */
        List<InspectRelation> queryList(InspectRelationQueryDto queryInspectRelationDto);


        /**
         * 分页查询裁剪检验关联表列表
         *
         * @param queryInspectRelationDto 查询裁剪检验关联表dto
         * @return 裁剪检验关联表列表
         */
        PageInfo<InspectRelationViewDto> queryInspectRelationPage(InspectRelationQueryDto queryInspectRelationDto);

        }
