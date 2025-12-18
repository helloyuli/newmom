package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.MarkerProp;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.MarkerPropAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 唛架配比主表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
public interface MarkerPropBiz extends IService<MarkerProp> {

        /**
         * 新增唛架配比主表信息
         *
         * @param addMarkerPropDto 新增唛架配比主表信息
         * @return 新增唛架配比主表信息
         */
        String add(MarkerPropAddDto addMarkerPropDto);


        /**
         * 批量新增唛架配比主表信息
         *
         * @param addMarkerPropDtoList 批量新增唛架配比主表信息
         * @return 批量新增唛架配比主表信息
         */
        List<MarkerProp> batchAdd(List<MarkerPropAddDto> addMarkerPropDtoList);


        /**
         * 更新唛架配比主表信息
         *
         * @param modifyMarkerPropDto 更新唛架配比主表信息
         * @return 更新唛架配比主表信息
         */
        Boolean update(MarkerPropModifyDto modifyMarkerPropDto);


        /**
         * 删除唛架配比主表信息
         *
         * @param id 唛架配比主表Id
         * @return 删除唛架配比主表信息
         */
        Boolean delete(String id);


        /**
         * 根据唛架配比主表ID查询唛架配比主表信息
         *
         * @param id 唛架配比主表ID
         * @return 根据唛架配比主表ID查询唛架配比主表信息
         */
    MarkerProp queryById(String id);


        /**
         * 根据条件查询唛架配比主表 信息
         *
         * @param queryMarkerPropDto 查询唛架配比主表dto
         * @return 唛架配比主表 信息
         */
    MarkerProp queryByModel(MarkerPropQueryDto queryMarkerPropDto);


        /**
         * 查询唛架配比主表列表（不分页）
         *
         * @param queryMarkerPropDto 查询唛架配比主表dto
         * @return 唛架配比主表列表
         */
        List<MarkerProp> queryList(MarkerPropQueryDto queryMarkerPropDto);


        /**
         * 分页查询唛架配比主表列表
         *
         * @param queryMarkerPropDto 查询唛架配比主表dto
         * @return 唛架配比主表列表
         */
        PageInfo<MarkerPropViewDto> queryMarkerPropPage(MarkerPropQueryDto queryMarkerPropDto);

        }
