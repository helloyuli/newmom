package com.cnatii.mom.product.service;


import com.cnatii.mom.common.product.dto.query.ModelTemplateDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ModelTemplateViewDto;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 模板管理明细表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-08-27
 */
public interface ModelTemplateDetailService {


    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateDetailViewDto }>
     */
    List<ModelTemplateDetailViewDto> queryList(ModelTemplateDetailQueryDto queryDto);


    /**
     * 模板报表
     *
     * @param queryDto 查询dto
     * @return {@link PageInfo }<{@link ModelTemplateDetailViewDto }>
     */
    PageInfo<ModelTemplateDetailViewDto> queryReportPage(ModelTemplateDetailQueryDto queryDto);

    /**
     * 查询报表列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ModelTemplateViewDto }>
     */
    List<ModelTemplateDetailViewDto> queryReportList(ModelTemplateDetailQueryDto queryDto);

    /**
     * 导出报表
     *
     * @param queryDto 查询dto
     */
    void exportReportExcel(ModelTemplateDetailQueryDto queryDto, HttpServletResponse response);
}
