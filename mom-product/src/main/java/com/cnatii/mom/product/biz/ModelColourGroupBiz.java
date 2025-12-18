package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelColourGroupAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelColourGroupModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelColourGroupQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelColourGroupViewDto;
import com.cnatii.mom.product.entity.ModelColourGroup;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式基础信息-关联色域 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelColourGroupBiz extends IService<ModelColourGroup> {

    /**
     * 新增款式基础信息-关联色域信息
     *
     * @param addModelColourGroupDto 新增款式基础信息-关联色域信息
     * @return 新增款式基础信息-关联色域信息
     */
    Boolean add(ModelColourGroupAddDto addModelColourGroupDto);


    /**
     * 批量新增款式基础信息-关联色域信息
     *
     * @param addModelColourGroupDtoList 批量新增款式基础信息-关联色域信息
     * @return 批量新增款式基础信息-关联色域信息
     */
    Boolean batchAdd(List<ModelColourGroupAddDto> addModelColourGroupDtoList);


    /**
     * 更新款式基础信息-关联色域信息
     *
     * @param modifyModelColourGroupDto 更新款式基础信息-关联色域信息
     * @return 更新款式基础信息-关联色域信息
     */
    Boolean update(ModelColourGroupModifyDto modifyModelColourGroupDto);


    /**
     * 删除款式基础信息-关联色域信息
     *
     * @param id 款式基础信息-关联色域Id
     * @return 删除款式基础信息-关联色域信息
     */
    Boolean delete(String id);


    /**
     * 根据款式基础信息-关联色域ID查询款式基础信息-关联色域信息
     *
     * @param id 款式基础信息-关联色域ID
     * @return 根据款式基础信息-关联色域ID查询款式基础信息-关联色域信息
     */
    ModelColourGroup queryById(String id);


    /**
     * 根据条件查询款式基础信息-关联色域 信息
     *
     * @param queryModelColourGroupDto 查询款式基础信息-关联色域dto
     * @return 款式基础信息-关联色域 信息
     */
    ModelColourGroup queryByModel(ModelColourGroupQueryDto queryModelColourGroupDto);


    /**
     * 查询款式基础信息-关联色域列表（不分页）
     *
     * @param queryModelColourGroupDto 查询款式基础信息-关联色域dto
     * @return 款式基础信息-关联色域列表
     */
    List<ModelColourGroup> queryList(ModelColourGroupQueryDto queryModelColourGroupDto);


    /**
     * 分页查询款式基础信息-关联色域列表
     *
     * @param queryModelColourGroupDto 查询款式基础信息-关联色域dto
     * @return 款式基础信息-关联色域列表
     */
    PageInfo<ModelColourGroupViewDto> queryModelColourGroupPage(ModelColourGroupQueryDto queryModelColourGroupDto);

    /**
     * 根据款式ID分页查询款式基础信息-关联色域列表
     *
     * @param queryModelColourGroupDto 模型基础信息-关联色域查询参数
     * @return 款式基础信息-关联色域列表
     */
    PageInfo<ModelColourGroupViewDto> queryModelColourGroupByModelIdPage(ModelColourGroupQueryDto queryModelColourGroupDto);

    /**
     * 根据查询条件删除款式基础信息-关联色域信息
     *
     * @param colourGroupQueryWrapper 查询条件
     */
    void deleteByQueryWrapper(QueryWrapper<ModelColourGroup> colourGroupQueryWrapper);

    /**
     * 根据款式ID查询款式基础信息-关联色域列表
     *
     * @param queryModelColourGroupDto 模型基础信息-关联色域查询参数
     * @return 款式基础信息-关联色域列表
     */
    List<ModelColourGroupViewDto> queryModelColourGroupByModelId(ModelColourGroupQueryDto queryModelColourGroupDto);
}
