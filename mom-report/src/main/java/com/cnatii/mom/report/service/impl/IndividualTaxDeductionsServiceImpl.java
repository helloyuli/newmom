package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.NumberUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.report.dto.add.IndividualTaxDeductionsAddDto;
import com.cnatii.mom.common.report.dto.modify.IndividualTaxDeductionsModifyDto;
import com.cnatii.mom.common.report.dto.query.IndividualTaxDeductionsQueryDto;
import com.cnatii.mom.report.biz.IndividualTaxDeductionsBiz;
import com.cnatii.mom.report.entity.IndividualTaxDeductions;
import com.cnatii.mom.report.mapper.IndividualTaxDeductionsMapper;
import com.cnatii.mom.report.service.IndividualTaxDeductionsService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiIndividualTaxDeductions;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.List;

/**
 * <p>
 * 个税附加专项扣除表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class IndividualTaxDeductionsServiceImpl implements IndividualTaxDeductionsService {

    @Resource
    private IndividualTaxDeductionsBiz biz;

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(IndividualTaxDeductionsQueryDto queryDto, HttpServletResponse response) {
        List<IndividualTaxDeductions> salaryDetails = biz.queryList(queryDto);
        if (CollUtil.isEmpty(salaryDetails)) {
            throw new CheckedException("没有数据可以导出");
        }
        List<EasyPoiIndividualTaxDeductions> exportList = IndividualTaxDeductionsMapper.INSTANCE.entityList2EasyPoiList(salaryDetails);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "个税附加专项扣除表", EasyPoiIndividualTaxDeductions.class, response);
    }

    /**
     * 导入excel
     *
     * @param file       文件
     * @param importDate 进口日期
     */
    @Override
    public void importExcel(MultipartFile file, String importDate) {
        InputStream fileStream;

        try {
            fileStream = file.getInputStream();
        } catch (IOException e) {
            throw new CheckedException("文件损坏，无法导入");
        }
        ImportParams params = new ImportParams();
        List<EasyPoiIndividualTaxDeductions> importList ;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiIndividualTaxDeductions.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入excel出错");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("excel为空，无法导入");
        }
        importList = importList.stream().filter(i-> StrUtil.isNotBlank(i.getName())).toList();
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("excel为空，无法导入");
        }
        List<IndividualTaxDeductions> individualTaxDeductions = biz.queryList(IndividualTaxDeductionsQueryDto.builder().importDate(importDate).build());
        if (CollUtil.isNotEmpty(individualTaxDeductions)) {
            biz.removeBatchByIds(individualTaxDeductions);
        }
        List<IndividualTaxDeductionsAddDto> batchAddList = IndividualTaxDeductionsMapper.INSTANCE.easyPoiList2AddList(importList);
        for (IndividualTaxDeductionsAddDto addDto : batchAddList) {
            addDto.setWorkNoName(addDto.getWorkNo() + addDto.getName());
            addDto.setImportDate(importDate);
            addDto.setTotalDeductions(NumberUtil.add(addDto.getChildrenEducation(), addDto.getContinuingEducation(),
                    addDto.getMajorMedicalExpenses(), addDto.getHousingLoanInterest(),
                    addDto.getHousingRent(), addDto.getSupportForElderly(), addDto.getCorporateAnnuity(),
                    addDto.getCommercialHealthInsurance(), addDto.getDeferredPension(),
                    addDto.getInfantCare(), addDto.getOtherDeductions()));
        }

        biz.batchAdd(batchAddList);
    }

    /**
     * 更新记录
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void update(IndividualTaxDeductionsModifyDto modifyDto) {
        IndividualTaxDeductions individualTaxDeductions = biz.queryById(modifyDto.getId());
        if (!StrUtil.equals(modifyDto.getName(), individualTaxDeductions.getName()) || !StrUtil.equals(modifyDto.getWorkNo(), individualTaxDeductions.getWorkNo())) {
            modifyDto.setWorkNoName(modifyDto.getWorkNo() + modifyDto.getName());
        }
        //重算合计
        modifyDto.setTotalDeductions(NumberUtil.add(modifyDto.getChildrenEducation(), modifyDto.getContinuingEducation(),
                modifyDto.getMajorMedicalExpenses(), modifyDto.getHousingLoanInterest(),
                modifyDto.getHousingRent(), modifyDto.getSupportForElderly(), modifyDto.getCorporateAnnuity(),
                modifyDto.getCommercialHealthInsurance(), modifyDto.getDeferredPension(),
                modifyDto.getInfantCare(), modifyDto.getOtherDeductions()));
        biz.update(modifyDto);
    }
}
