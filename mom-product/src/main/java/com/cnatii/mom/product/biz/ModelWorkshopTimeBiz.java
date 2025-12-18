package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelWorkshopTime;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopTimeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopTimeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopTimeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopTimeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段时间 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
public interface ModelWorkshopTimeBiz extends IService<ModelWorkshopTime> {

        /**
         * 新增款式-加工方案-工段时间信息
         *
         * @param addModelWorkshopTimeDto 新增款式-加工方案-工段时间信息
         * @return 新增款式-加工方案-工段时间信息
         */
        Boolean add(ModelWorkshopTimeAddDto addModelWorkshopTimeDto);


        /**
         * 批量新增款式-加工方案-工段时间信息
         *
         * @param addModelWorkshopTimeDtoList 批量新增款式-加工方案-工段时间信息
         * @return 批量新增款式-加工方案-工段时间信息
         */
        Boolean batchAdd(List<ModelWorkshopTimeAddDto> addModelWorkshopTimeDtoList);


        /**
         * 更新款式-加工方案-工段时间信息
         *
         * @param modifyModelWorkshopTimeDto 更新款式-加工方案-工段时间信息
         * @return 更新款式-加工方案-工段时间信息
         */
        Boolean update(ModelWorkshopTimeModifyDto modifyModelWorkshopTimeDto);


        /**
         * 删除款式-加工方案-工段时间信息
         *
         * @param id 款式-加工方案-工段时间Id
         * @return 删除款式-加工方案-工段时间信息
         */
        Boolean delete(String id);


        /**
         * 根据款式-加工方案-工段时间ID查询款式-加工方案-工段时间信息
         *
         * @param id 款式-加工方案-工段时间ID
         * @return 根据款式-加工方案-工段时间ID查询款式-加工方案-工段时间信息
         */
    ModelWorkshopTime queryById(String id);


        /**
         * 根据条件查询款式-加工方案-工段时间 信息
         *
         * @param queryModelWorkshopTimeDto 查询款式-加工方案-工段时间dto
         * @return 款式-加工方案-工段时间 信息
         */
    ModelWorkshopTime queryByModel(ModelWorkshopTimeQueryDto queryModelWorkshopTimeDto);


        /**
         * 查询款式-加工方案-工段时间列表（不分页）
         *
         * @param queryModelWorkshopTimeDto 查询款式-加工方案-工段时间dto
         * @return 款式-加工方案-工段时间列表
         */
        List<ModelWorkshopTime> queryList(ModelWorkshopTimeQueryDto queryModelWorkshopTimeDto);


        /**
         * 分页查询款式-加工方案-工段时间列表
         *
         * @param queryModelWorkshopTimeDto 查询款式-加工方案-工段时间dto
         * @return 款式-加工方案-工段时间列表
         */
        PageInfo<ModelWorkshopTimeViewDto> queryModelWorkshopTimePage(ModelWorkshopTimeQueryDto queryModelWorkshopTimeDto);

        }
