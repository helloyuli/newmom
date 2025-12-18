package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelExportUtil;
import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ExportParams;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.LocalDateTimeUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.core.exception.ServiceException;
import com.cnatii.mom.common.enums.report.Suit;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.report.dto.add.PatchworkPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.query.PatchworkPriceMaintainQueryDto;
import com.cnatii.mom.report.biz.PatchworkPriceMaintainBiz;
import com.cnatii.mom.report.entity.PatchworkPriceMaintain;
import com.cnatii.mom.report.mapper.PatchworkPriceMaintainMapper;
import com.cnatii.mom.report.service.PatchworkPriceMaintainService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiPatchworkPriceMaintainVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 补片单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@Service
public class PatchworkPriceMaintainServiceImpl implements PatchworkPriceMaintainService {

    @Resource
    private PatchworkPriceMaintainBiz biz;

    @Resource
    private CommonLogic commonLogic;

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(PatchworkPriceMaintainQueryDto queryDto, HttpServletResponse response) {
        List<PatchworkPriceMaintain> patchworkPriceMaintains = biz.queryList(queryDto);
        if (CollUtil.isEmpty(patchworkPriceMaintains)) {
            throw new CheckedException("没有可以导出得数据");
        }
        List<EasyPoiPatchworkPriceMaintainVo> exportListVo = PatchworkPriceMaintainMapper.INSTANCE.entityList2PoiList(patchworkPriceMaintains);
        ExcelUtil.exportExcel(exportListVo, LocalDate.now() + "补片单价维护表", EasyPoiPatchworkPriceMaintainVo.class, response);
    }

    /**
     * 导入excel
     *
     * @param file 文件
     */
    @Override
    public void importExcel(MultipartFile file) {
        ImportParams params = new ImportParams();
        params.setTitleRows(1);
        List<EasyPoiPatchworkPriceMaintainVo> importExcel = null;
        try {
            importExcel = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiPatchworkPriceMaintainVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入失败");
        }
        if (CollUtil.isEmpty(importExcel)) {
            throw new CheckedException("没有可以导入得数据");
        }
        importExcel = importExcel.stream().filter(i->StrUtil.isNotBlank(i.getModelCode())).toList();
        if (CollUtil.isEmpty(importExcel)) {
            throw new CheckedException("没有可以导入得数据");
        }
        //月份导入校验
        List<String> monthList = importExcel.stream().map(EasyPoiPatchworkPriceMaintainVo::getMonth).distinct().toList();
        if (CollUtil.isEmpty(monthList) || monthList.size() > 1) {
            throw new CheckedException("导入文件存在多个月份/月份均为空");
        }
        //内外套装款号统一
        for (EasyPoiPatchworkPriceMaintainVo tmpImportVo : importExcel) {
            if (tmpImportVo.getModelCode().contains(Suit.INSIDE.getName())) {
                tmpImportVo.setModelCode(tmpImportVo.getModelCode().trim().replace(Suit.INSIDE.getName(), ""));
            }
            if (tmpImportVo.getModelCode().contains(Suit.OUTSIDE.getName())) {
                tmpImportVo.setModelCode(tmpImportVo.getModelCode().trim().replace(Suit.OUTSIDE.getName(), ""));
            }
            if (tmpImportVo.getModelCode().contains(Suit.UP.getName())) {
                tmpImportVo.setModelCode(tmpImportVo.getModelCode().trim().replace(Suit.UP.getName(), ""));
            }
            if (tmpImportVo.getModelCode().contains(Suit.DOWN.getName())) {
                tmpImportVo.setModelCode(tmpImportVo.getModelCode().trim().replace(Suit.DOWN.getName(), ""));
            }
        }
        List<PatchworkPriceMaintainAddDto> batchAddList = new ArrayList<>();
        importExcel.stream().collect(Collectors.groupingBy(EasyPoiPatchworkPriceMaintainVo::getModelCode)).forEach((modelCode, tmpList) -> {
            PatchworkPriceMaintainAddDto tmpAdd = PatchworkPriceMaintainMapper.INSTANCE.poi2AddDto(tmpList.get(0));
            if (tmpList.size() > 1) {
                tmpAdd.setPatchworkLaborPrice(tmpList.stream().map(EasyPoiPatchworkPriceMaintainVo::getPatchworkLaborPrice).reduce(BigDecimal::add).orElse(BigDecimal.ZERO));
            }
            batchAddList.add(tmpAdd);
        });
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.remove(new LambdaQueryWrapper<PatchworkPriceMaintain>().eq(PatchworkPriceMaintain::getMonth, monthList.get(0)));
            biz.batchAdd(batchAddList);
        }
    }

    /**
     * 导出excel模板
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcelTemplate(PatchworkPriceMaintainQueryDto queryDto, HttpServletResponse response) {
        if (StrUtil.isBlank(queryDto.getMonth())) {
            throw new CheckedException("月份不能为空");
        }
        LocalDate selectParam = LocalDateTimeUtil.parseDate(queryDto.getMonth(), "yyyy-MM");
        LocalDateTime startTime = selectParam.withDayOfMonth(1).atTime(0, 0, 0);
        LocalDateTime endTime = selectParam.withDayOfMonth(selectParam.lengthOfMonth()).atTime(23, 59, 59);
        List<String> modelCodeList = getModelCodeList(startTime, endTime);
        List<EasyPoiPatchworkPriceMaintainVo> exportTemplate = new ArrayList<>();
        for (String modelCode : modelCodeList) {
            EasyPoiPatchworkPriceMaintainVo tmpVo = new EasyPoiPatchworkPriceMaintainVo();
            tmpVo.setModelCode(modelCode);
            tmpVo.setMonth(queryDto.getMonth());
            exportTemplate.add(tmpVo);
        }
        ExportParams params = new ExportParams();
        params.setSheetName(LocalDate.now() + "补片单价维护模板");
        params.setTitle(LocalDate.now() + "补片单价维护模板");
        Workbook sheets = ExcelExportUtil.exportExcel(params, EasyPoiPatchworkPriceMaintainVo.class, exportTemplate);
        // 设置响应头
        String fileName = LocalDateTimeUtil.format(LocalDate.now(), "yyyyMMdd") + "补片单价维护模板" + ".xlsx";
        response.setContentType("application/vnd.ms-excel");
        // 将工作簿写入响应输出流
        try {
            response.setHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            sheets.write(response.getOutputStream());
            sheets.close();
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }
    }

    private List<String> getModelCodeList(LocalDateTime startTime, LocalDateTime endTime) {
        List<String> modelCodeList = commonLogic.getAnalysisModelCodeList(startTime, endTime);
        List<PatchworkPriceMaintain> patchworkPriceMaintainList = biz.queryList(PatchworkPriceMaintainQueryDto.builder().modelCodeList(modelCodeList).build());
        List<String> concateModelCodeList = null;
        if (CollUtil.isNotEmpty(patchworkPriceMaintainList)) {
            concateModelCodeList = patchworkPriceMaintainList.stream().map(PatchworkPriceMaintain::getModelCode).distinct().toList();
            List<String> finalConcateModelCodeList = concateModelCodeList;
            modelCodeList = modelCodeList.stream().filter(i -> !finalConcateModelCodeList.contains(i)).toList();
            if (CollUtil.isEmpty(modelCodeList)) {
                throw new CheckedException("当月工价创建没有新增的款");
            }
        }
        return modelCodeList;
    }

}
