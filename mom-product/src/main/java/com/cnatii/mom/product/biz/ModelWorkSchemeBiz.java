package com.cnatii.mom.product.biz;

import com.cnatii.mom.product.entity.ModelWorkScheme;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.add.ModelWorkSchemeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkSchemeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkSchemeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkSchemeViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 款式-加工方案 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-10-19
 */
public interface ModelWorkSchemeBiz extends IService<ModelWorkScheme> {

    /**
     * 新增款式-加工方案信息
     *
     * @param addModelWorkSchemeDto 新增款式-加工方案信息
     * @return 新增款式-加工方案信息
     */
    String add(ModelWorkSchemeAddDto addModelWorkSchemeDto);


    /**
     * 批量新增款式-加工方案信息
     *
     * @param addModelWorkSchemeDtoList 批量新增款式-加工方案信息
     * @return 批量新增款式-加工方案信息
     */
    Boolean batchAdd(List<ModelWorkSchemeAddDto> addModelWorkSchemeDtoList);


    /**
     * 更新款式-加工方案信息
     *
     * @param modifyModelWorkSchemeDto 更新款式-加工方案信息
     * @return 更新款式-加工方案信息
     */
    Boolean update(ModelWorkSchemeModifyDto modifyModelWorkSchemeDto);


    /**
     * 删除款式-加工方案信息
     *
     * @param id 款式-加工方案Id
     * @return 删除款式-加工方案信息
     */
    Boolean delete(String id);


    /**
     * 根据款式-加工方案ID查询款式-加工方案信息
     *
     * @param id 款式-加工方案ID
     * @return 根据款式-加工方案ID查询款式-加工方案信息
     */
    ModelWorkScheme queryById(String id);


    /**
     * 根据条件查询款式-加工方案 信息
     *
     * @param queryModelWorkSchemeDto 查询款式-加工方案dto
     * @return 款式-加工方案 信息
     */
    ModelWorkScheme queryByModel(ModelWorkSchemeQueryDto queryModelWorkSchemeDto);


    /**
     * 查询款式-加工方案列表（不分页）
     *
     * @param queryModelWorkSchemeDto 查询款式-加工方案dto
     * @return 款式-加工方案列表
     */
    List<ModelWorkScheme> queryList(ModelWorkSchemeQueryDto queryModelWorkSchemeDto);


    /**
     * 分页查询款式-加工方案列表
     *
     * @param queryModelWorkSchemeDto 查询款式-加工方案dto
     * @return 款式-加工方案列表
     */
    PageInfo<ModelWorkSchemeViewDto> queryModelWorkSchemePage(ModelWorkSchemeQueryDto queryModelWorkSchemeDto);

    /**
     * 根据模型编号查询所有数据
     *
     * @param modelCode 模型编号
     * @return 模型编号数据
     */
    List<ModelWorkScheme> selectModelCode(String modelCode);
}
