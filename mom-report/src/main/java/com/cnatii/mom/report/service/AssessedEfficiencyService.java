package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.add.AssessedEfficiencyAddDto;
import com.cnatii.mom.common.report.dto.query.AssessedEfficiencyQueryDto;
import com.cnatii.mom.common.report.dto.view.AssessedEfficiencyViewDto;
import com.cnatii.mom.report.entity.AssessedEfficiency;

import java.util.List;

/**
 * <p>
 * 核定效率维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-22
 */
public interface AssessedEfficiencyService {


    /**
     * 动态查询核定效率表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link AssessedEfficiencyViewDto }>
     */
    List<AssessedEfficiencyViewDto> queryAssessedEfficiencyList(AssessedEfficiencyQueryDto queryDto);


    /**
     * 新增或修改核定效率
     *
     * @param addDto 添加dto
     */
    void create(AssessedEfficiencyAddDto addDto);
}
