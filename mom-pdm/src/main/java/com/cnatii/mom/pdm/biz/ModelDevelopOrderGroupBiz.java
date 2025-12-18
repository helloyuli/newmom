package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelDevelopOrderGroup;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelDevelopOrderGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDevelopOrderGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDevelopOrderGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDevelopOrderGroupViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 开发订单货号表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-05
 */
public interface ModelDevelopOrderGroupBiz extends IService<ModelDevelopOrderGroup> {

    /**
     * 新增开发订单货号表信息
     *
     * @param addModelDevelopOrderGroupDto 新增开发订单货号表信息
     * @return 新增开发订单货号表信息
     */
    Boolean add(ModelDevelopOrderGroupAddDto addModelDevelopOrderGroupDto);


    /**
     * 批量新增开发订单货号表信息
     *
     * @param addModelDevelopOrderGroupDtoList 批量新增开发订单货号表信息
     * @return 批量新增开发订单货号表信息
     */
    Boolean batchAdd(List<ModelDevelopOrderGroupAddDto> addModelDevelopOrderGroupDtoList);


    /**
     * 更新开发订单货号表信息
     *
     * @param modifyModelDevelopOrderGroupDto 更新开发订单货号表信息
     * @return 更新开发订单货号表信息
     */
    Boolean update(ModelDevelopOrderGroupModifyDto modifyModelDevelopOrderGroupDto);


    /**
     * 删除开发订单货号表信息
     *
     * @param id 开发订单货号表Id
     * @return 删除开发订单货号表信息
     */
    Boolean delete(String id);


    /**
     * 根据开发订单货号表ID查询开发订单货号表信息
     *
     * @param id 开发订单货号表ID
     * @return 根据开发订单货号表ID查询开发订单货号表信息
     */
    ModelDevelopOrderGroup queryById(String id);


    /**
     * 根据条件查询开发订单货号表 信息
     *
     * @param queryModelDevelopOrderGroupDto 查询开发订单货号表dto
     * @return 开发订单货号表 信息
     */
    ModelDevelopOrderGroup queryByModel(ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto);


    /**
     * 查询开发订单货号表列表（不分页）
     *
     * @param queryModelDevelopOrderGroupDto 查询开发订单货号表dto
     * @return 开发订单货号表列表
     */
    List<ModelDevelopOrderGroup> queryList(ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto);


    /**
     * 分页查询开发订单货号表列表
     *
     * @param queryModelDevelopOrderGroupDto 查询开发订单货号表dto
     * @return 开发订单货号表列表
     */
    PageInfo<ModelDevelopOrderGroupViewDto> queryModelDevelopOrderGroupPage(ModelDevelopOrderGroupQueryDto queryModelDevelopOrderGroupDto);

    /**
     * 根据条件分页查询开发订单货号表列表
     *
     * @param queryDto 筛选条件
     * @return 开发订单货号表列表
     */
    PageInfo<ModelDevelopOrderGroupViewDto> queryTaskAndProocessPage(ModelDevelopOrderGroupQueryDto queryDto);

    /**
     * 根据条件分页查询开发订单货号表列表（不分页）
     *
     * @param queryDto 筛选条件
     * @return 开发订单货号表列表
     */
    List<ModelDevelopOrderGroupViewDto> queryTaskAndProocessList(ModelDevelopOrderGroupQueryDto queryDto);
}
