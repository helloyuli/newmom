package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.modify.IndividualTaxDeductionsModifyDto;
import com.cnatii.mom.common.report.dto.query.IndividualTaxDeductionsQueryDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 个税附加专项扣除表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
public interface IndividualTaxDeductionsService {

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    void exportExcel(IndividualTaxDeductionsQueryDto queryDto, HttpServletResponse response);


    /**
     * 导入excel
     *
     * @param file       文件
     * @param importDate 进口日期
     */
    void importExcel(MultipartFile file, String importDate);


    /**
     * 更新记录
     *
     * @param modifyDto 修改数据
     */
    void update(IndividualTaxDeductionsModifyDto modifyDto);
}
