package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.CuttingPriceMaintainQueryDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 裁剪单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface CuttingPriceMaintainService {

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportExcel(CuttingPriceMaintainQueryDto queryDto, HttpServletResponse response);

    /**
     * 导入excel
     *
     * @param file 文件
     */
    void importExcel(MultipartFile file);


    /**
     * 导出excel模板
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportExcelTemplate(CuttingPriceMaintainQueryDto queryDto, HttpServletResponse response);
}
