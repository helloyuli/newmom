package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.BundlePriceMaintainQueryDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 车捆条单价维护表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface BundlePriceMaintainService {

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportExcel(BundlePriceMaintainQueryDto queryDto, HttpServletResponse response);

    /**
     * 导入excel
     *
     * @param file 文件
     */
    void importExcel(MultipartFile file);
}
