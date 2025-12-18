package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.product.dto.query.ModelQueryDto;
import com.cnatii.mom.pdm.vo.output.ModelSamplingSummaryGetVo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

public interface ModelSamplingSummaryService {
    /**
     * 根据条件查询款式样衣汇总表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSamplingSummaryGetVo }>
     * @author lifuhao
     * @date 2025/08/19 20:16:41
     */
    List<ModelSamplingSummaryGetVo> queryModelSamplingSummary(ModelQueryDto queryDto);

    /**
     * 根据条件查询款式样衣汇总明细表 （二级菜单）
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSamplingSummaryGetVo }>
     * @author lifuhao
     * @date 2025/08/19 20:16:33
     */
    List<ModelSamplingSummaryGetVo> queryModelSamplingSummaryDetail(ModelQueryDto queryDto);

    /**
     * 查询款式样衣汇总明细版师汇总信息 （三级菜单）
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelSamplingSummaryGetVo }>
     * @author lifuhao
     * @date 2025/08/19 20:16:25
     */
    List<ModelSamplingSummaryGetVo> queryModelSamplingPatternMakerSummary(ModelQueryDto queryDto);

    /**
     * 配送表-导出
     * @param queryDto
     * @param response
     */
    void modelSamplingSummaryExport(ModelQueryDto queryDto, HttpServletResponse response);
}
