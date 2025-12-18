package com.cnatii.mom.pdm.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataBrandClient;
import com.cnatii.mom.common.data.client.DataDictionaryDetailClient;
import com.cnatii.mom.common.data.dto.query.DataBrandQueryDto;
import com.cnatii.mom.common.data.dto.query.DataDictionaryDetailQueryDto;
import com.cnatii.mom.common.data.dto.view.DataBrandViewDto;
import com.cnatii.mom.common.data.dto.view.DataDictionaryDetailViewDto;
import com.cnatii.mom.common.enums.data.SelectDataSource;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleProductionReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleProductionReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskQualityMeasureQueryDto;
import com.cnatii.mom.common.pdm.dto.query.SampleProductionReportQueryDto;
import com.cnatii.mom.common.product.client.ProductModelClient;
import com.cnatii.mom.common.product.dto.view.ModelViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskQualityMeasureBiz;
import com.cnatii.mom.pdm.biz.SampleProductionReportBiz;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskQualityMeasure;
import com.cnatii.mom.pdm.entity.SampleProductionReport;
import com.cnatii.mom.pdm.service.SampleProductionReportService;
import com.cnatii.mom.pdm.vo.input.SampleProductionReportImportDto;
import com.cnatii.mom.pdm.vo.input.SampleProductionReportPutVo;
import com.cnatii.mom.pdm.vo.output.SampleProductionReportExportGetVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * <p>
 * 样衣产量报表表 服务实现类
 * </p>
 *
 * @author hhm
 * @since 2025-07-09
 */
 @Service
 public class SampleProductionReportServiceImpl implements SampleProductionReportService {

    @Resource
    private SampleProductionReportBiz biz;

    @Resource
    private ModelSamplingTaskQualityMeasureBiz qualityMeasureBiz;

    @Resource
    private DataDictionaryDetailClient dataDictionaryDetailClient;

    @Resource
    private DataBrandClient dataBrandClient;

    @Resource
    private ProductModelClient productModelClient;

    @Override
    public RestResult<String> importCsvOrExcel(MultipartFile file) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new ServiceException("文件损坏，无法导入");
        }

        ImportParams params = new ImportParams();
        List<SampleProductionReportImportDto> importList;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, SampleProductionReportImportDto.class, params);
        } catch (Exception e) {
            return RestResult.fail("导入Excel出错");
        }

        // 调用方法保存导入的数据
        boolean result = saveImportData(importList);
        return result ? RestResult.success("导入成功") : RestResult.fail("导入失败");

    }


    private boolean saveImportData(List<SampleProductionReportImportDto> importList) {
        if (CollUtil.isEmpty(importList)) {
            return false;
        }

        List<SampleProductionReport> reportList = new ArrayList<>();
        for (SampleProductionReportImportDto dto : importList) {
            SampleProductionReport report = new SampleProductionReport();
            report.setModelCode(dto.getModelCode());
            report.setStyleClassifyName(dto.getStyleClassifyName());
            report.setBrandName(dto.getBrandName());
            report.setQuarterDictionaryDetailName(dto.getQuarterDictionaryDetailName());
            report.setStageDictionaryDetailName(dto.getStageDictionaryDetailName());
            report.setInspectionWorkHoursReport(dto.getInspectionWorkHoursReport());
            report.setReportMonth(dto.getReportMonth());
            report.setSewingUnitPrice(dto.getSewingUnitPrice());
            report.setSampleMultiple(dto.getSampleMultiple());
            report.setSampleUnitPrice(dto.getSampleUnitPrice());
            // 计算 totalCost
            int hours = (dto.getInspectionWorkHoursReport() != null) ? dto.getInspectionWorkHoursReport().intValue() : 0;
            BigDecimal costPerHour = (dto.getSewingUnitPrice() != null) ? dto.getSewingUnitPrice() : BigDecimal.ZERO;
            int mult = (dto.getSampleMultiple() != null) ? dto.getSampleMultiple() : 0;

            BigDecimal totalCost = costPerHour
                    .multiply(BigDecimal.valueOf(hours))
                    .multiply(BigDecimal.valueOf(mult));
            report.setTotalCost(totalCost);

            reportList.add(report);
        }

        // 2. 查询数据库中已有的数据
        List<SampleProductionReport> existingReports = new ArrayList<>();
        if (reportList.size() > 0) {
            List<String> modelCodes = reportList.stream().map(SampleProductionReport::getModelCode).distinct().toList();
            List<String> styleClassifyNames = reportList.stream().map(SampleProductionReport::getStyleClassifyName).distinct().toList();
            List<String> brandNames = reportList.stream().map(SampleProductionReport::getBrandName).distinct().toList();
            List<String> quarterNames = reportList.stream().map(SampleProductionReport::getQuarterDictionaryDetailName).distinct().toList();
            List<String> stageNames = reportList.stream().map(SampleProductionReport::getStageDictionaryDetailName).distinct().toList();
            List<String> reportMonths = reportList.stream().map(SampleProductionReport::getReportMonth).distinct().toList();

            existingReports = biz.queryList(SampleProductionReportQueryDto.builder()
                    .modelCodeList(modelCodes)
                    .styleClassifyNameList(styleClassifyNames)
                    .brandNameList(brandNames)
                    .quarterDictionaryDetailNameList(quarterNames)
                    .stageDictionaryDetailNameList(stageNames)
                    .reportMonthList(reportMonths)
                    .build());
        }

        // 3. 构建唯一标识 map：key = 组合主键，value = 实体
        Map<String, SampleProductionReport> existingMap = existingReports.stream()
                .collect(Collectors.toMap(this::generateUniqueKey, Function.identity()));

        // 4. 分离 insert 和 update 列表
        List<SampleProductionReport> toInsert = new ArrayList<>();
        List<SampleProductionReport> toUpdate = new ArrayList<>();

        for (SampleProductionReport report : reportList) {
            String key = generateUniqueKey(report);
            if (existingMap.containsKey(key)) {
                // 更新已有记录的非主键字段
                SampleProductionReport dbReport = existingMap.get(key);
                dbReport.setInspectionWorkHoursReport(report.getInspectionWorkHoursReport());
                dbReport.setSewingUnitPrice(report.getSewingUnitPrice());
                dbReport.setSampleMultiple(report.getSampleMultiple());
                dbReport.setSampleUnitPrice(report.getSampleUnitPrice());
                // 更新时同样计算 totalCost
                BigDecimal totalCost = dbReport.getSewingUnitPrice()
                        .multiply(BigDecimal.valueOf(dbReport.getInspectionWorkHoursReport()))
                        .multiply(BigDecimal.valueOf(dbReport.getSampleMultiple()));
                dbReport.setTotalCost(totalCost);
                toUpdate.add(dbReport);
            } else {
                toInsert.add(report);
            }
        }

        // 5. 执行批量操作
        boolean insertSuccess = true;
        boolean updateSuccess = true;

        if (!toInsert.isEmpty()) {
            insertSuccess = biz.saveBatch(toInsert);
        }

        if (!toUpdate.isEmpty()) {
            updateSuccess = biz.updateBatchById(toUpdate); // 确保支持批量更新
        }

        return insertSuccess && updateSuccess;
    }

    /**
     * 生成唯一标识 key，用于匹配新旧数据
     */
    private String generateUniqueKey(SampleProductionReport report) {
        return String.join("|",
                report.getModelCode(),
                report.getStyleClassifyName(),
                report.getBrandName(),
                report.getQuarterDictionaryDetailName(),
                report.getStageDictionaryDetailName(),
                report.getReportMonth());
    }


    @Override
    public void exportExcel(List<SampleProductionReportExportGetVo> getVoList, HttpServletResponse response) {
        if (CollUtil.isEmpty(getVoList)){
            throw new CheckedException("没有可导出的数据");
        }
        ExcelUtil.exportExcel(getVoList, "打样任务报表", SampleProductionReportExportGetVo.class, response);
    }

    @Override
    public Boolean updateReport(SampleProductionReportModifyDto reportDto) {
        LocalDate currentDate = LocalDate.now(); // 获取当前日期
        LocalDate firstDayOfMonth = currentDate.with(TemporalAdjusters.firstDayOfMonth()); // 当月第一天
        LocalDate lastDayOfMonth = currentDate.with(TemporalAdjusters.lastDayOfMonth());   // 当月最后一天

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM"); // 定义格式
        String formattedDate = currentDate.format(formatter);
        ModelViewDto modelViewDto = productModelClient.queryById(reportDto.getModelId());
        SampleProductionReportQueryDto dtoBuilder = SampleProductionReportQueryDto.builder()
                .modelCode(modelViewDto.getModelCode())
                .styleClassifyName(modelViewDto.getStyleClassifyName())
                .brandName(modelViewDto.getBrandName())
                .quarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName())
                .stageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName())
                .reportMonth(formattedDate)
                .build();
        SampleProductionReport sampleProductionReport = biz.queryByModel(dtoBuilder);

        ModelSamplingTaskQualityMeasureQueryDto measureQueryDto = ModelSamplingTaskQualityMeasureQueryDto.builder()
                .modelCode(reportDto.getModelCode())
                .styleClassifyName(reportDto.getStyleClassifyName())
                .brandId(modelViewDto.getBrandId())
                .quarterDictionaryDetailCode(modelViewDto.getQuarterDictionaryDetailCode())
                .stageDictionaryDetailCode(modelViewDto.getStageDictionaryDetailCode())
                .build();
        List<ModelSamplingTaskQualityMeasure> measureList = qualityMeasureBiz.list(new QueryWrapper<ModelSamplingTaskQualityMeasure>()
                .eq("model_code", measureQueryDto.getModelCode())
                .eq("style_classify_name", measureQueryDto.getStyleClassifyName())
                .eq("brand_id", measureQueryDto.getBrandId())
                .eq("quarter_dictionary_detail_code", measureQueryDto.getQuarterDictionaryDetailCode())
                .eq("stage_dictionary_detail_code", measureQueryDto.getStageDictionaryDetailCode())
                .ge("quality_report_date", firstDayOfMonth) // 质检报工时间 >= 月初
                .le("quality_report_date", lastDayOfMonth)); // 质检报工时间 <= 月末
        int measureSize = CollUtil.isNotEmpty(measureList) ? measureList.size() : 0;

        if (sampleProductionReport != null) {
            // 更新逻辑
            sampleProductionReport.setInspectionWorkHoursReport(measureSize);
            sampleProductionReport.setSewingUnitPrice(modelViewDto.getSewingUnitPrice());
            sampleProductionReport.setSampleMultiple(modelViewDto.getSewingUnitPrice().intValue());
            sampleProductionReport.setSampleUnitPrice(modelViewDto.getSewingUnitPrice());
            // 修复：正确计算totalCost
            BigDecimal totalCost = BigDecimal.valueOf(measureSize)
                    .multiply(modelViewDto.getSewingUnitPrice())
                    .multiply(modelViewDto.getSewingUnitPrice());
            sampleProductionReport.setTotalCost(totalCost);
            // 其他字段更新逻辑...
            return biz.updateById(sampleProductionReport);
        } else {
            // 新增逻辑
            SampleProductionReportAddDto newReport = new SampleProductionReportAddDto();
            newReport.setModelCode(reportDto.getModelCode());
            newReport.setStyleClassifyName(reportDto.getStyleClassifyName());
            newReport.setBrandName(modelViewDto.getBrandName());
            newReport.setQuarterDictionaryDetailName(modelViewDto.getQuarterDictionaryDetailName());
            newReport.setStageDictionaryDetailName(modelViewDto.getStageDictionaryDetailName());
            newReport.setInspectionWorkHoursReport(measureSize);
            newReport.setReportMonth(formattedDate);
            newReport.setSewingUnitPrice(modelViewDto.getSewingUnitPrice());
            newReport.setSampleMultiple(modelViewDto.getSewingUnitPrice().intValue());
            newReport.setSampleUnitPrice(modelViewDto.getSewingUnitPrice());
            // 修复：正确计算totalCost
            BigDecimal totalCost = BigDecimal.valueOf(measureSize)
                    .multiply(modelViewDto.getSewingUnitPrice())
                    .multiply(modelViewDto.getSewingUnitPrice());
            newReport.setTotalCost(totalCost);
            // 设置其他字段...
            return biz.add(newReport);
        }
    }
}
