package com.cnatii.mom.product.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.fasterxml.jackson.databind.node.ObjectNode;
import jakarta.servlet.http.HttpServletResponse;

/**
 * <p>
 * 双周计划明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
public interface BiweeklyPlanItemReportService {


    /**
     * 配送表查询
     *
     * @param queryDto
     * @param isPage
     * @return
     */
    RestResult<ObjectNode> deliveryStatistic(BiweeklyPlanItemQueryDto queryDto,Boolean isPage);

    /**
     * 配送变表头
     * @param queryVo2Dto
     * @return
     */
    RestResult<ObjectNode> deliveryStatisticTableTitle(BiweeklyPlanItemQueryDto queryVo2Dto);

    /**
     * 配送表-导出
     *
     * @param queryVo  查询vo
     * @param response 响应
     * @author lifuhao
     * @date 2025/06/20 19:53:23
     */
    void deliveryStatisticExport(BiweeklyPlanItemQueryDto queryVo, HttpServletResponse response);
}
