package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskQualityViewDto;
import com.cnatii.mom.pdm.vo.input.ModelSamplingTaskQualityPostVo;
import com.cnatii.mom.pdm.vo.query.ModelSamplingTaskQualityQueryVo;
import com.github.pagehelper.PageInfo;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检返工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
public interface ModelSamplingTaskQualityService {

    /**
     * 新增打样管理样衣质检返工表
     *
     * @param addDto 新增打样管理样衣质检返工表参数
     * @return 新增结果
     */
    Boolean add(ModelSamplingTaskQualityAddDto addDto);

    /**
     * 查询打样管理样衣质检汇总
     *
     * @param queryVo 修改打样管理样衣质检返工表参数
     * @return 查询结果
     */
    JSONObject queryQualityRecord(ModelSamplingTaskQualityQueryVo queryVo);

    /**
     *  查询打样管理样衣质检返工表
     *
     * @param queryDto 查询打样管理样衣质检返工表参数
     * @return {@link PageInfo }<{@link ModelSamplingTaskQualityViewDto }>
     */
    PageInfo<ModelSamplingTaskQualityViewDto> queryQualityDefect(ModelSamplingTaskQualityQueryDto queryDto);

    /**
     * 保存打样管理样衣质检返工表
     *
     * @param postVo 保存打样管理样衣质检返工表参数
     * @return 保存结果
     */
    Boolean saveTaskQuality(@Valid ModelSamplingTaskQualityPostVo postVo);
}
