package com.cnatii.mom.pdm.service;

import com.alibaba.fastjson.JSONObject;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskClothingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskClothingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskClothingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskClothingReportViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检报工表 服务类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
public interface ModelSamplingTaskClothingReportService {

    /**
     * 新增打样管理样衣质检报工表
     *
     * @param addDto 新增打样管理样衣质检报工表
     * @return 新增结果
     */
    Boolean reportSubmit(ModelSamplingTaskClothingReportAddDto addDto);

    /**
     * 查询打样管理样衣质检报工表
     *
     * @param queryDto 查询打样管理样衣质检报工表
     * @return 查询结果
     */
    JSONObject queryReportSum(ModelSamplingTaskClothingReportQueryDto queryDto);
}
