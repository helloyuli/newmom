package com.cnatii.mom.product.service;


import com.cnatii.mom.common.product.dto.query.ModelAnalysisProcessQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisQueryDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 款式工序法分析工序表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
public interface ModelAnalysisProcessTaService {
    /**
     * 款式工序导入
     *
     * @param file      文件
     * @param analysisId   工序分析主键
     * @param versionNumber 文章编号
     */
    void taImportExcel(MultipartFile file, String analysisId, Integer versionNumber);

    /**
     *  工序分析导出
     *
     * @param analysisQueryDto 查询参数
     * @param response 响应
     */
    void taProcessExportExcel(ModelAnalysisQueryDto analysisQueryDto, HttpServletResponse response);
}
