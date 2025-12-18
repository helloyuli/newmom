package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.product.entity.Model;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式基础信息 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-09-18
 */
public interface ModelBiz extends IService<Model> {

    /**
     * 新增款式基础信息信息
     *
     * @param addModelDto 新增款式基础信息信息
     * @return 新增款式基础信息信息
     */
    Boolean add(ModelAddDto addModelDto);


    /**
     * 批量新增款式基础信息信息
     *
     * @param addModelDtoList 批量新增款式基础信息信息
     * @return 批量新增款式基础信息信息
     */
    Boolean batchAdd(List<ModelAddDto> addModelDtoList);


    /**
     * 更新款式基础信息信息
     *
     * @param modifyModelDto 更新款式基础信息信息
     * @return 更新款式基础信息信息
     */
    Boolean update(ModelModifyDto modifyModelDto);


    /**
     * 删除款式基础信息信息
     *
     * @param id 款式基础信息Id
     * @return 删除款式基础信息信息
     */
    Boolean delete(String id);


    /**
     * 根据款式基础信息ID查询款式基础信息信息
     *
     * @param id 款式基础信息ID
     * @return 根据款式基础信息ID查询款式基础信息信息
     */
    Model queryById(String id);


    /**
     * 根据条件查询款式基础信息 信息
     *
     * @param queryModelDto 查询款式基础信息dto
     * @return 款式基础信息 信息
     */
    Model queryByModel(ModelQueryDto queryModelDto);


    /**
     * 查询款式基础信息列表（不分页）
     *
     * @param queryModelDto 查询款式基础信息dto
     * @return 款式基础信息列表
     */
    List<Model> queryList(ModelQueryDto queryModelDto);
    /**
     * 查询款式id
     *
     * @param queryModelDto 查询款式基础信息dto
     * @return 款式基础信息列表
     */
    List<String> queryIdList(ModelQueryDto queryModelDto);


    /**
     * 查询款式基础信息列表（不分页）
     *
     * @param ids 查询款式基础信息dto
     * @return 款式基础信息列表
     */
    List<Model> queryBatchList(List<String> ids);


    /**
     * 分页查询款式基础信息列表
     *
     * @param queryModelDto 查询款式基础信息dto
     * @return 款式基础信息列表
     */
    PageInfo<ModelViewDto> queryModelPage(ModelQueryDto queryModelDto);

    /**
     * 分页查询款式基础信息列表
     *
     * @param queryModelDto 订单统计dto
     * @return 款式基础信息列表
     */
    PageInfo<ModelViewDto> queryOrderStatisticPage(ModelQueryDto queryModelDto);

    /**
     * 配套统计分页
     *
     * @param queryDto
     * @return
     */
    PageInfo<ModelViewDto> statisticsPage(ModelQueryDto queryDto);
}
