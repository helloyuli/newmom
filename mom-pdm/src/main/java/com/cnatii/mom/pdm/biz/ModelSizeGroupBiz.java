package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSizeGroup;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式尺寸表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
public interface ModelSizeGroupBiz extends IService<ModelSizeGroup> {

    /**
     * 新增款式尺寸表信息
     *
     * @param addModelSizeGroupDto 新增款式尺寸表信息
     * @return 新增款式尺寸表信息
     */
    Boolean add(ModelSizeGroupAddDto addModelSizeGroupDto);


    /**
     * 批量新增款式尺寸表信息
     *
     * @param addModelSizeGroupDtoList 批量新增款式尺寸表信息
     * @return 批量新增款式尺寸表信息
     */
    Boolean batchAdd(List<ModelSizeGroupAddDto> addModelSizeGroupDtoList);


    /**
     * 更新款式尺寸表信息
     *
     * @param modifyModelSizeGroupDto 更新款式尺寸表信息
     * @return 更新款式尺寸表信息
     */
    Boolean update(ModelSizeGroupModifyDto modifyModelSizeGroupDto);


    /**
     * 删除款式尺寸表信息
     *
     * @param id 款式尺寸表Id
     * @return 删除款式尺寸表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式尺寸表ID查询款式尺寸表信息
     *
     * @param id 款式尺寸表ID
     * @return 根据款式尺寸表ID查询款式尺寸表信息
     */
    ModelSizeGroup queryById(String id);


    /**
     * 根据条件查询款式尺寸表 信息
     *
     * @param queryModelSizeGroupDto 查询款式尺寸表dto
     * @return 款式尺寸表 信息
     */
    ModelSizeGroup queryByModel(ModelSizeGroupQueryDto queryModelSizeGroupDto);


    /**
     * 查询款式尺寸表列表（不分页）
     *
     * @param queryModelSizeGroupDto 查询款式尺寸表dto
     * @return 款式尺寸表列表
     */
    List<ModelSizeGroup> queryList(ModelSizeGroupQueryDto queryModelSizeGroupDto);


    /**
     * 分页查询款式尺寸表列表
     *
     * @param queryModelSizeGroupDto 查询款式尺寸表dto
     * @return 款式尺寸表列表
     */
    PageInfo<ModelSizeGroupViewDto> queryModelSizeGroupPage(ModelSizeGroupQueryDto queryModelSizeGroupDto);

}
