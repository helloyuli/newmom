package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasure;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸尺码表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
public interface ModelSamplingTaskQualityMeasureBiz extends IService<ModelSamplingTaskQualityMeasure> {

    /**
     * 新增任务质检款式尺寸尺码表信息
     *
     * @param addModelSamplingTaskQualityMeasureDto 新增任务质检款式尺寸尺码表信息
     * @return 新增任务质检款式尺寸尺码表信息
     */
    Boolean add(ModelSamplingTaskQualityMeasureAddDto addModelSamplingTaskQualityMeasureDto);


    /**
     * 批量新增任务质检款式尺寸尺码表信息
     *
     * @param addModelSamplingTaskQualityMeasureDtoList 批量新增任务质检款式尺寸尺码表信息
     * @return 批量新增任务质检款式尺寸尺码表信息
     */
    Boolean batchAdd(List<ModelSamplingTaskQualityMeasureAddDto> addModelSamplingTaskQualityMeasureDtoList);


    /**
     * 更新任务质检款式尺寸尺码表信息
     *
     * @param modifyModelSamplingTaskQualityMeasureDto 更新任务质检款式尺寸尺码表信息
     * @return 更新任务质检款式尺寸尺码表信息
     */
    Boolean update(ModelSamplingTaskQualityMeasureModifyDto modifyModelSamplingTaskQualityMeasureDto);


    /**
     * 删除任务质检款式尺寸尺码表信息
     *
     * @param id 任务质检款式尺寸尺码表Id
     * @return 删除任务质检款式尺寸尺码表信息
     */
    Boolean delete(String id);


    /**
     * 根据任务质检款式尺寸尺码表ID查询任务质检款式尺寸尺码表信息
     *
     * @param id 任务质检款式尺寸尺码表ID
     * @return 根据任务质检款式尺寸尺码表ID查询任务质检款式尺寸尺码表信息
     */
    ModelSamplingTaskQualityMeasure queryById(String id);


    /**
     * 根据条件查询任务质检款式尺寸尺码表 信息
     *
     * @param queryModelSamplingTaskQualityMeasureDto 查询任务质检款式尺寸尺码表dto
     * @return 任务质检款式尺寸尺码表 信息
     */
    ModelSamplingTaskQualityMeasure queryByModel(ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto);


    /**
     * 查询任务质检款式尺寸尺码表列表（不分页）
     *
     * @param queryModelSamplingTaskQualityMeasureDto 查询任务质检款式尺寸尺码表dto
     * @return 任务质检款式尺寸尺码表列表
     */
    List<ModelSamplingTaskQualityMeasure> queryList(ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto);


    /**
     * 分页查询任务质检款式尺寸尺码表列表
     *
     * @param queryModelSamplingTaskQualityMeasureDto 查询任务质检款式尺寸尺码表dto
     * @return 任务质检款式尺寸尺码表列表
     */
    PageInfo<ModelSamplingTaskQualityMeasureViewDto> queryModelSamplingTaskQualityMeasurePage(ModelSamplingTaskQualityMeasureQueryDto queryModelSamplingTaskQualityMeasureDto);

}
