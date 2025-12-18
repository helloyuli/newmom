package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureAddDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureViewDto;
import com.cnatii.mom.pdm.vo.output.ModelDetailBarcodeGetVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetNewVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.cnatii.mom.pdm.vo.output.ModelStuffingInfoGetVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityMeasureQueryVo;

import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸尺码表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
public interface ModelSamplingTaskQualityMeasureService {

    /**
     * 新增任务质检款式尺寸尺码表
     *
     * @param addDto 任务质检款式尺寸尺码表新增参数
     * @return 是否新增成功
     */
    Boolean add(ModelSamplingTaskQualityMeasureAddDto addDto);

    /**
     * 查询任务质检款式尺寸尺码表列表
     *
     * @param queryDto 查询参数
     * @return 任务质检款式尺寸尺码表列表
     */
    List<ModelSamplingTaskQualityMeasureViewDto> queryList(ModelSamplingTaskQualityMeasureQueryDto queryDto);

    /**
     * 查询质检报工尺码tab页签
     * @param qualityMeasureDto
     * @return
     */
    List<ModelSamplingTaskQualityMeasureViewDto> measureTab(ModelSamplingTaskQualityMeasureQueryDto qualityMeasureDto);

    /**
     * 查询分页数据
     * @param qualityMeasureDto
     * @return
     */
    RestResult<List<ModelSamplingTaskQualityMeasureGetNewVo>> queryPage(ModelSamplingTaskQualityMeasureQueryDto qualityMeasureDto);

    /**
     * 查询样衣码打印数据
     * @param queryVo2Dto
     * @return
     */
    List<ModelDetailBarcodeGetVo> queryDetailBarcodePrintList(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto);

    /**
     * 查询填充信息打印数据
     *
     * @param queryVo2Dto
     * @return
     */
    List<ModelStuffingInfoGetVo> queryStuffingInfoPrintList(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto);

    /**
     * 查询样衣码规格打印数据
     * @param queryVo2Dto
     * @return
     */
    ModelSamplingTaskQualityMeasureGetVo querySizeGroupList(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto);

    /**
     * 更新打印状态
     * @param queryVo2Dto
     * @return
     */
    Boolean updatePrintStatus(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto);

    /**
     * 查询质检样衣报工记录
     * @param queryVo
     * @return
     */
    JSONObject queryQualityMeasureRecord(ModelSamplingTaskQualityMeasureQueryVo queryVo);

    /**
     * 批量查询样衣码规格打印数据
     * @param queryVo2Dto 查询条件
     * @return 批量规格打印数据列表
     */
    List<ModelSamplingTaskQualityMeasureGetVo> querySizeGroupListBatch(ModelSamplingTaskQualityMeasureQueryDto queryVo2Dto);
}
