package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.csv.CsvImportUtil;
import cn.afterturn.easypoi.csv.entity.CsvImportParams;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.report.dto.add.WelfareSubsidiesAddDto;
import com.cnatii.mom.common.report.dto.query.WelfareSubsidiesQueryDto;
import com.cnatii.mom.report.biz.WelfareSubsidiesBiz;
import com.cnatii.mom.report.entity.WelfareSubsidies;
import com.cnatii.mom.report.mapper.WelfareSubsidiesMapper;
import com.cnatii.mom.report.service.WelfareSubsidiesService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiAccountingDetailVo;
import com.cnatii.mom.report.vo.input.poi.EasyWelfareSubsidiesVo;
import jakarta.servlet.http.HttpServletResponse;
import jxl.WorkbookSettings;

import jxl.Workbook;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 固定薪及非福利性补贴 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@Service
@RequiredArgsConstructor
public class WelfareSubsidiesServiceImpl implements WelfareSubsidiesService {

    private final WelfareSubsidiesBiz biz;


    @Override
    public void importExcel(String month, MultipartFile file){
        ImportParams params = new ImportParams();
        List<EasyWelfareSubsidiesVo> importList;
        try {
            WorkbookSettings workbookSettings = new WorkbookSettings();
            workbookSettings.setEncoding("GBK");
            Workbook workbook = Workbook.getWorkbook(file.getInputStream(), workbookSettings);
            // 获取第一个工作表
            jxl.Sheet sheet = workbook.getSheet(0);
            // 写入 xlsx 格式
            org.apache.poi.ss.usermodel.Workbook poiWorkbook = new XSSFWorkbook();
            org.apache.poi.ss.usermodel.Sheet poiSheet = poiWorkbook.createSheet();
            // 遍历读取数据并写入新文件
            for (int row = 0; row < sheet.getRows(); row++) {
                Row poiRow = poiSheet.createRow(row);
                for (int column = 0; column < sheet.getColumns(); column++) {
                    jxl.Cell cell = sheet.getCell(column, row);
                    String contents = cell.getContents();
                    poiRow.createCell(column).setCellValue(contents);
                }
            }
            // 写入到新的 InputStream
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            poiWorkbook.write(outputStream);
            outputStream.close();
            workbook.close();
            byte[] bytes = outputStream.toByteArray();
            importList = ExcelImportUtil.importExcel(new ByteArrayInputStream(bytes), EasyWelfareSubsidiesVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入失败");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        // 去除最后一条数据
        importList.remove(importList.size() - 1);

        // 固定薪
        BigDecimal fixedSalary = importList.stream().filter(i -> !"裁剪组".equals(i.getDeptName()) && !"超市组".equals(i.getDeptName())
                        && i.getGuaranteeSubsidy() != null)
                .map(EasyWelfareSubsidiesVo::getFixedSalary).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);

        // 保底补贴
        BigDecimal guaranteeSubsidy = importList.stream().filter(i -> i.getGuaranteeSubsidy() != null)
                .map(EasyWelfareSubsidiesVo::getGuaranteeSubsidy).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);

        // 产值抽成
        BigDecimal productivityAward = importList.stream().filter(i -> i.getProductivityAward() != null && !"裁剪组".equals(i.getDeptName()) && !"超市组".equals(i.getDeptName()))
                .map(EasyWelfareSubsidiesVo::getProductivityAward).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);

        // ESG工资补贴
        BigDecimal esgBasicSalary = importList.stream().filter(i -> i.getEsgBasicSalary() != null)
                .map(EasyWelfareSubsidiesVo::getEsgBasicSalary).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);

        // 代事业部补贴
        BigDecimal assistantDeptSubsidy = importList.stream().filter(i -> i.getAssistantDeptSubsidy() != null)
                .map(EasyWelfareSubsidiesVo::getAssistantDeptSubsidy).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);

        // 绩效考核奖
        BigDecimal performanceAppraisalAward = importList.stream().filter(i -> i.getPerformanceAppraisalAward() != null)
                .map(EasyWelfareSubsidiesVo::getPerformanceAppraisalAward).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);

        // 技能津贴
        BigDecimal skillSubsidy = importList.stream().filter(i -> i.getSkillSubsidy() != null)
                .map(EasyWelfareSubsidiesVo::getSkillSubsidy).reduce(BigDecimal::add).orElse(BigDecimal.ZERO);

        String[] project = {"固定薪", "保底补贴", "产值抽成", "ESG工资补贴", "代事业部补贴", "绩效考核奖", "技能津贴"};
        BigDecimal[] amountOfMoney = {fixedSalary, guaranteeSubsidy, productivityAward, esgBasicSalary, assistantDeptSubsidy, performanceAppraisalAward, skillSubsidy};

        List<WelfareSubsidiesAddDto> batchAddList = new ArrayList<>();
        for (int i = 0; i < project.length; i++) {
            WelfareSubsidiesAddDto welfareSubsidiesAddDto = new WelfareSubsidiesAddDto();
            welfareSubsidiesAddDto.setMonth(month);
            welfareSubsidiesAddDto.setProject(project[i]);
            welfareSubsidiesAddDto.setAmountOfMoney(amountOfMoney[i]);
            batchAddList.add(welfareSubsidiesAddDto);
        }
        if (CollUtil.isNotEmpty(batchAddList)){
            biz.batchAdd(batchAddList);
        }
    }

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(WelfareSubsidiesQueryDto queryDto, HttpServletResponse response) {
        List<WelfareSubsidies> welfareSubsidies = biz.queryList(queryDto);
        if (CollUtil.isEmpty(welfareSubsidies)) {
            throw new CheckedException("没有可以导出得数据");
        }
        List<EasyWelfareSubsidiesVo> exportList = WelfareSubsidiesMapper.INSTANCE.entityList2EasyVoList(welfareSubsidies);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "固定薪及非福利性补贴", EasyWelfareSubsidiesVo.class, response);
    }

}
