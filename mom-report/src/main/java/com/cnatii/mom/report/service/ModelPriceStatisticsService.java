package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.ModelPriceStatisticsQueryDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 货号工价统计表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface ModelPriceStatisticsService {

    /**
     * 导入excel
     *
     * @param file 文件
     */
    void importExcel(MultipartFile file);


    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportExcel(ModelPriceStatisticsQueryDto queryDto, HttpServletResponse response);


    /**
     * 同步工价信息
     *
     * @param queryDto 查询dto
     */
    void synchronizeLaborPriceInformation(ModelPriceStatisticsQueryDto queryDto);
}
