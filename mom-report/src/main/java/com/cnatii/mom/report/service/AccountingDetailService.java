package com.cnatii.mom.report.service;

import com.cnatii.mom.common.report.dto.query.AccountingDetailQueryDto;
import com.cnatii.mom.common.report.dto.view.AccountingDetailViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

/**
 * <p>
 * 核算明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
public interface AccountingDetailService {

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
    void exportExcel(AccountingDetailQueryDto queryDto, HttpServletResponse response);


    /**
     * 数据匹配
     *
     * @param queryDto 查询dto
     */
    void dataMatching(AccountingDetailQueryDto queryDto);

    /**
     * 分页查询
     *
     * @param queryAccountingDetailDto 查询会计明细数据
     * @return {@link PageInfo }<{@link AccountingDetailViewDto }>
     * @author lifuhao
     * @date 2025/04/03 16:24:44
     */
    PageInfo<AccountingDetailViewDto> queryAccountingDetailPage(AccountingDetailQueryDto queryAccountingDetailDto);
}
