package com.cnatii.mom.pdm.biz;

import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasureDetail;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureDetailViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
public interface ModelSamplingTaskQualityMeasureDetailBiz extends IService<ModelSamplingTaskQualityMeasureDetail> {

    /**
     * 新增任务质检款式尺寸详情表信息
     *
     * @param addModelSamplingTaskQualityMeasureDetailDto 新增任务质检款式尺寸详情表信息
     * @return 新增任务质检款式尺寸详情表信息
     */
    Boolean add(ModelSamplingTaskQualityMeasureDetailAddDto addModelSamplingTaskQualityMeasureDetailDto);


    /**
     * 批量新增任务质检款式尺寸详情表信息
     *
     * @param addModelSamplingTaskQualityMeasureDetailDtoList 批量新增任务质检款式尺寸详情表信息
     * @return 批量新增任务质检款式尺寸详情表信息
     */
    Boolean batchAdd(List<ModelSamplingTaskQualityMeasureDetailAddDto> addModelSamplingTaskQualityMeasureDetailDtoList);


    /**
     * 更新任务质检款式尺寸详情表信息
     *
     * @param modifyModelSamplingTaskQualityMeasureDetailDto 更新任务质检款式尺寸详情表信息
     * @return 更新任务质检款式尺寸详情表信息
     */
    Boolean update(ModelSamplingTaskQualityMeasureDetailModifyDto modifyModelSamplingTaskQualityMeasureDetailDto);


    /**
     * 删除任务质检款式尺寸详情表信息
     *
     * @param id 任务质检款式尺寸详情表Id
     * @return 删除任务质检款式尺寸详情表信息
     */
    Boolean delete(String id);


    /**
     * 根据任务质检款式尺寸详情表ID查询任务质检款式尺寸详情表信息
     *
     * @param id 任务质检款式尺寸详情表ID
     * @return 根据任务质检款式尺寸详情表ID查询任务质检款式尺寸详情表信息
     */
    ModelSamplingTaskQualityMeasureDetail queryById(String id);


    /**
     * 根据条件查询任务质检款式尺寸详情表 信息
     *
     * @param queryModelSamplingTaskQualityMeasureDetailDto 查询任务质检款式尺寸详情表dto
     * @return 任务质检款式尺寸详情表 信息
     */
    ModelSamplingTaskQualityMeasureDetail queryByModel(ModelSamplingTaskQualityMeasureDetailQueryDto queryModelSamplingTaskQualityMeasureDetailDto);


    /**
     * 查询任务质检款式尺寸详情表列表（不分页）
     *
     * @param queryModelSamplingTaskQualityMeasureDetailDto 查询任务质检款式尺寸详情表dto
     * @return 任务质检款式尺寸详情表列表
     */
    List<ModelSamplingTaskQualityMeasureDetail> queryList(ModelSamplingTaskQualityMeasureDetailQueryDto queryModelSamplingTaskQualityMeasureDetailDto);


    /**
     * 分页查询任务质检款式尺寸详情表列表
     *
     * @param queryModelSamplingTaskQualityMeasureDetailDto 查询任务质检款式尺寸详情表dto
     * @return 任务质检款式尺寸详情表列表
     */
    PageInfo<ModelSamplingTaskQualityMeasureDetailViewDto> queryModelSamplingTaskQualityMeasureDetailPage(ModelSamplingTaskQualityMeasureDetailQueryDto queryModelSamplingTaskQualityMeasureDetailDto);

}
