package com.cnatii.mom.pdm.service;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.pdm.dto.add.SampleProductionReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleProductionReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleProductionReportViewDto;
import com.cnatii.mom.pdm.vo.input.SampleProductionReportPutVo;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportExportGetVo;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportGetVo;
import com.github.pagehelper.PageInfo;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

/**
 * <p>
 * 样衣产量报表表 服务类
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
public interface SampleProductionReportService {
    /**
     * 导入excel
     * 款式部位批量导入excel
     *
     * @param file 文件
     */
    RestResult<String> importCsvOrExcel(MultipartFile file);
    /**
     * 导出excel
     * 款式部位批量导入excel
     *
     * @param getVoList 文件
     */
    void exportExcel(List<SampleProductionReportExportGetVo> getVoList, HttpServletResponse response);

    Boolean updateReport(SampleProductionReportModifyDto putSampleProductionReportDto);
}
