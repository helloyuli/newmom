package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityMeasureDetailAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityMeasureDetailModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureDetailQueryDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityMeasureDetailViewDto;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasureDetail;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityMeasurePutVo;
import com.cnatii.mom.pdm.vo.output.ModelSamplingTaskQualityMeasureGetVo;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸详情表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
public interface ModelSamplingTaskQualityMeasureDetailService {

    /**
     * 提交保存尺寸详情数据
     *
     * @param putVo 提交保存尺寸详情数据 参数
     * @return 添加结果
     */
    Boolean submitSave(ModelSamplingTaskQualityMeasurePutVo putVo);

    /**
     * 根据任务、尺码查询尺寸详情数据
     *
     * @param queryDto 查询条件
     * @return 任务质检款式尺寸详情表列表
     */
    List<ModelSamplingTaskQualityMeasureDetailViewDto> queryMeasureDetailList(ModelSamplingTaskQualityMeasureDetailQueryDto queryDto);

    /**
     * 查询尺码详情数据
     *
     * @param queryDto 查询条件
     * @return 尺寸详情数据
     */
    ModelSamplingTaskQualityMeasureGetVo queryTabMeasureDetail(ModelSamplingTaskQualityMeasureQueryDto queryDto);
    /**
     * 提交保存尺寸详情数据
     *
     * @param putVo 提交保存尺寸详情数据 参数
     * @return 添加结果
     */
    Boolean submitNewSave(ModelSamplingTaskQualityMeasurePutVo putVo);
}
