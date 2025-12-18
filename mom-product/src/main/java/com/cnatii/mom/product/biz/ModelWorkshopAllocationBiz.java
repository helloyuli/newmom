package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelWorkshopAllocation;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopAllocationAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopAllocationModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段分配表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
public interface ModelWorkshopAllocationBiz extends IService<ModelWorkshopAllocation> {

    /**
     * 新增款式-加工方案-工段分配表信息
     *
     * @param addModelWorkshopAllocationDto 新增款式-加工方案-工段分配表信息
     * @return 新增款式-加工方案-工段分配表信息
     */
    Boolean add(ModelWorkshopAllocationAddDto addModelWorkshopAllocationDto);


    /**
     * 批量新增款式-加工方案-工段分配表信息
     *
     * @param addModelWorkshopAllocationDtoList 批量新增款式-加工方案-工段分配表信息
     * @return 批量新增款式-加工方案-工段分配表信息
     */
    Boolean batchAdd(List<ModelWorkshopAllocationAddDto> addModelWorkshopAllocationDtoList);


    /**
     * 更新款式-加工方案-工段分配表信息
     *
     * @param modifyModelWorkshopAllocationDto 更新款式-加工方案-工段分配表信息
     * @return 更新款式-加工方案-工段分配表信息
     */
    Boolean update(ModelWorkshopAllocationModifyDto modifyModelWorkshopAllocationDto);


    /**
     * 删除款式-加工方案-工段分配表信息
     *
     * @param id 款式-加工方案-工段分配表Id
     * @return 删除款式-加工方案-工段分配表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式-加工方案-工段分配表ID查询款式-加工方案-工段分配表信息
     *
     * @param id 款式-加工方案-工段分配表ID
     * @return 根据款式-加工方案-工段分配表ID查询款式-加工方案-工段分配表信息
     */
    ModelWorkshopAllocation queryById(String id);


    /**
     * 根据条件查询款式-加工方案-工段分配表 信息
     *
     * @param queryModelWorkshopAllocationDto 查询款式-加工方案-工段分配表dto
     * @return 款式-加工方案-工段分配表 信息
     */
    ModelWorkshopAllocation queryByModel(ModelWorkshopAllocationQueryDto queryModelWorkshopAllocationDto);


    /**
     * 查询款式-加工方案-工段分配表列表（不分页）
     *
     * @param queryModelWorkshopAllocationDto 查询款式-加工方案-工段分配表dto
     * @return 款式-加工方案-工段分配表列表
     */
    List<ModelWorkshopAllocation> queryList(ModelWorkshopAllocationQueryDto queryModelWorkshopAllocationDto);


    /**
     * 分页查询款式-加工方案-工段分配表列表
     *
     * @param queryModelWorkshopAllocationDto 查询款式-加工方案-工段分配表dto
     * @return 款式-加工方案-工段分配表列表
     */
    PageInfo<ModelWorkshopAllocationViewDto> queryModelWorkshopAllocationPage(ModelWorkshopAllocationQueryDto queryModelWorkshopAllocationDto);

}
