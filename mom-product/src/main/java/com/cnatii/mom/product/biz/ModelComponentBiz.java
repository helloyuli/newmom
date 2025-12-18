package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelComponent;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelComponentAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelComponentModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelComponentQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelComponentViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式基础信息-部件表 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-13
 */
public interface ModelComponentBiz extends IService<ModelComponent> {

    /**
     * 新增款式基础信息-部件表信息
     *
     * @param addModelComponentDto 新增款式基础信息-部件表信息
     * @return 新增款式基础信息-部件表信息
     */
    Boolean add(ModelComponentAddDto addModelComponentDto);


    /**
     * 批量新增款式基础信息-部件表信息
     *
     * @param addModelComponentDtoList 批量新增款式基础信息-部件表信息
     * @return 批量新增款式基础信息-部件表信息
     */
    Boolean batchAdd(List<ModelComponentAddDto> addModelComponentDtoList);


    /**
     * 更新款式基础信息-部件表信息
     *
     * @param modifyModelComponentDto 更新款式基础信息-部件表信息
     * @return 更新款式基础信息-部件表信息
     */
    Boolean update(ModelComponentModifyDto modifyModelComponentDto);


    /**
     * 删除款式基础信息-部件表信息
     *
     * @param id 款式基础信息-部件表Id
     * @return 删除款式基础信息-部件表信息
     */
    Boolean delete(String id);


    /**
     * 根据款式基础信息-部件表ID查询款式基础信息-部件表信息
     *
     * @param id 款式基础信息-部件表ID
     * @return 根据款式基础信息-部件表ID查询款式基础信息-部件表信息
     */
    ModelComponent queryById(String id);


    /**
     * 根据条件查询款式基础信息-部件表 信息
     *
     * @param queryModelComponentDto 查询款式基础信息-部件表dto
     * @return 款式基础信息-部件表 信息
     */
    ModelComponent queryByModel(ModelComponentQueryDto queryModelComponentDto);


    /**
     * 查询款式基础信息-部件表列表（不分页）
     *
     * @param queryModelComponentDto 查询款式基础信息-部件表dto
     * @return 款式基础信息-部件表列表
     */
    List<ModelComponent> queryList(ModelComponentQueryDto queryModelComponentDto);

    /**
     * 分页查询款式基础信息-部件表列表
     *
     * @param queryModelComponentDto 查询款式基础信息-部件表dto
     * @return 款式基础信息-部件表列表
     */
    PageInfo<ModelComponentViewDto> queryModelComponentPage(ModelComponentQueryDto queryModelComponentDto);

}
