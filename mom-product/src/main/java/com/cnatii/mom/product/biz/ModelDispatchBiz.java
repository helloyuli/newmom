package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelDispatchAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelDispatchModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelDispatchQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelDispatchViewDto;
import com.cnatii.mom.product.entity.ModelDispatch;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式信息-派工 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
public interface ModelDispatchBiz extends IService<ModelDispatch> {

    /**
     * 新增款式信息-派工信息
     *
     * @param addModelDispatchDto 新增款式信息-派工信息
     * @return 新增款式信息-派工信息
     */
    Boolean add(ModelDispatchAddDto addModelDispatchDto);


    /**
     * 批量新增款式信息-派工信息
     *
     * @param addModelDispatchDtoList 批量新增款式信息-派工信息
     * @return 批量新增款式信息-派工信息
     */
    Boolean batchAdd(List<ModelDispatchAddDto> addModelDispatchDtoList);


    /**
     * 更新款式信息-派工信息
     *
     * @param modifyModelDispatchDto 更新款式信息-派工信息
     * @return 更新款式信息-派工信息
     */
    Boolean update(ModelDispatchModifyDto modifyModelDispatchDto);


    /**
     * 删除款式信息-派工信息
     *
     * @param id 款式信息-派工Id
     * @return 删除款式信息-派工信息
     */
    Boolean delete(String id);


    /**
     * 根据款式信息-派工ID查询款式信息-派工信息
     *
     * @param id 款式信息-派工ID
     * @return 根据款式信息-派工ID查询款式信息-派工信息
     */
    ModelDispatch queryById(String id);


    /**
     * 根据条件查询款式信息-派工 信息
     *
     * @param queryModelDispatchDto 查询款式信息-派工dto
     * @return 款式信息-派工 信息
     */
    ModelDispatch queryByModel(ModelDispatchQueryDto queryModelDispatchDto);


    /**
     * 查询款式信息-派工列表（不分页）
     *
     * @param queryModelDispatchDto 查询款式信息-派工dto
     * @return 款式信息-派工列表
     */
    List<ModelDispatch> queryList(ModelDispatchQueryDto queryModelDispatchDto);


    /**
     * 分页查询款式信息-派工列表
     *
     * @param queryModelDispatchDto 查询款式信息-派工dto
     * @return 款式信息-派工列表
     */
    PageInfo<ModelDispatchViewDto> queryModelDispatchPage(ModelDispatchQueryDto queryModelDispatchDto);

    List<ModelDispatch> dispatchList(List<String> modelIdAllList, Boolean isDispatch);

    /**
     * 删除数据根据modelId
     * @param modelId
     * @return
     */
    Boolean batchDeleteByModelId(String modelId);
}
