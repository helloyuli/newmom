package com.cnatii.mom.crop.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.crop.dto.add.InspectAddDto;
import com.cnatii.mom.common.crop.dto.query.InspectQueryDto;
import com.cnatii.mom.common.crop.dto.view.InspectViewDto;
import com.cnatii.mom.common.entity.vo.DynamicTableTitleVo;
import com.cnatii.mom.common.product.dto.query.MatingStatisticQueryDto;
import com.cnatii.mom.common.product.dto.view.MatingStatisticViewDto;
import com.cnatii.mom.crop.vo.output.InspectReportVo;
import com.cnatii.mom.crop.vo.output.QualityTestTypeGetVo;
import com.cnatii.mom.crop.vo.query.InspectQueryReportVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;

import java.util.List;

/**
 * <p>
 * 裁剪检验 服务类
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
public interface InspectService {
    /**
     * 配套统计
     *
     * @param queryDto
     * @return
     */
    List<MatingStatisticViewDto> matingStatistic(MatingStatisticQueryDto queryDto);

    Boolean add(InspectAddDto addDto);

    Boolean updateStatus(List<String> idList);

    PageInfo<InspectViewDto> queryInspectPage(InspectQueryDto queryInspectDto);

    /**
     * 验片报表
     *
     * @param queryInspectDto
     * @return
     */
    PageInfo<InspectReportVo> queryReportPage(InspectQueryReportVo queryInspectDto);

    /**
     * 导出报表
     *
     * @param queryInspectDto
     * @return
     */
    void exportReport(InspectQueryReportVo queryInspectDto, HttpServletResponse response);

    RestResult<List<QualityTestTypeGetVo>> queryPartWorkshop(String instructFormPrintId);

    /**
     * 验片明细报表详情
     * @param queryInspectVo
     * @return
     */
    List<Object> queryDetailByReport(InspectQueryReportVo queryInspectVo);

    DynamicTableTitleVo queryDetailTableTitleByReport(InspectQueryReportVo queryInspectVo);

    Boolean addBatch(InspectAddDto addDto);
}
