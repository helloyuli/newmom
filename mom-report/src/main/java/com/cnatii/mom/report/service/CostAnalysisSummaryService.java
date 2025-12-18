package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.CostAnalysisSummaryQueryDto;
import com.cnatii.mom.common.report.dto.view.CostAnalysisSummaryViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 成本分析汇总表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-11-06
 */
public interface CostAnalysisSummaryService {


    /**
     * 分页查询成本分析汇总表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link CostAnalysisSummaryViewDto }>
     */
    PageInfo<CostAnalysisSummaryViewDto> queryPage(CostAnalysisSummaryQueryDto queryDto);


    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportExcel(CostAnalysisSummaryQueryDto queryDto, HttpServletResponse response);


    /**
     * 导入excel
     *
     * @param file 文件
     */
    void importExcel(MultipartFile file);
}
