package com.cnatii.mom.report.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.hanger.dto.query.ProductionModelQueryDto;
import com.cnatii.mom.common.hanger.dto.query.YieldAnalysisInfoQueryDto;
import com.cnatii.mom.report.vo.output.ProductionModelComparisonGetVo;
import com.cnatii.mom.report.vo.output.ProductionModelGetVo;

import java.util.List;

/**
 * @Description: 款式生产
 * @Author: sxm
 * @Date: 2024/8/7 11:36
 */
public interface ProductionModelService {


    /**
     * @Description: 在产款式分页查询
     * @Author: sxm
     * @Date: 2024/8/7 11:37
     */
    RestResult<List<ProductionModelGetVo>> queryProductionModel(ProductionModelQueryDto queryDto);

    /**
     * @Description: 移动端款式生产对比
     * @Author: sxm
     * @Date: 2024/4/16 11:27
     */
    List<ProductionModelComparisonGetVo> queryModelProductionComparison(YieldAnalysisInfoQueryDto queryDto);
}
