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
import com.cnatii.mom.common.report.dto.add.CuttingPriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.query.CuttingPriceMaintainQueryDto;
import com.cnatii.mom.report.biz.CuttingPriceMaintainBiz;
import com.cnatii.mom.report.entity.CuttingPriceMaintain;
import com.cnatii.mom.report.mapper.CuttingPriceMaintainMapper;
import com.cnatii.mom.report.service.CuttingPriceMaintainService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiCuttingPriceMaintainVo;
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
 * 裁剪单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
@Slf4j
public class CuttingPriceMaintainServiceImpl implements CuttingPriceMaintainService {

    @Resource
    private CuttingPriceMaintainBiz biz;

    @Resource
    private CommonLogic commonLogic;
    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(CuttingPriceMaintainQueryDto queryDto, HttpServletResponse response) {
        List<CuttingPriceMaintain> cuttingPriceMaintains = biz.queryList(queryDto);
        if (CollUtil.isEmpty(cuttingPriceMaintains)) {
            throw new CheckedException("没有可以导出得数据");
        }
        List<EasyPoiCuttingPriceMaintainVo> easyPoiCuttingPriceMaintainVos = CuttingPriceMaintainMapper.INSTANCE.entityList2EasyPoiList(cuttingPriceMaintains);
        ExcelUtil.exportExcel(easyPoiCuttingPriceMaintainVos, LocalDate.now() + "裁剪单价维护表", EasyPoiCuttingPriceMaintainVo.class, response);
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
//        params.setLastOfInvalidRow(3);
        List<EasyPoiCuttingPriceMaintainVo> importExcel;
        try {
            importExcel = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiCuttingPriceMaintainVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入失败");
        }
        if (CollUtil.isEmpty(importExcel)) {
            throw new CheckedException("没有可以导入得数据");
        }
        importExcel = importExcel.stream().filter(i-> StrUtil.isNotBlank(i.getModelCode())).toList();
        if (CollUtil.isEmpty(importExcel)) {
            throw new CheckedException("没有可以导入得数据");
        }
        //内外套装款号统一
        for (EasyPoiCuttingPriceMaintainVo tmpImportVo : importExcel) {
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
        List<CuttingPriceMaintainAddDto> batchAddList = new ArrayList<>();
        importExcel.stream().collect(Collectors.groupingBy(EasyPoiCuttingPriceMaintainVo::getModelCode)).forEach((modelCode, tmpList)->{
            CuttingPriceMaintainAddDto tmpAdd = CuttingPriceMaintainMapper.INSTANCE.poi2AddDto(tmpList.get(0));
            if (tmpList.size() > 1) {
                tmpAdd.setCuttingPrice(tmpList.stream().map(EasyPoiCuttingPriceMaintainVo::getCuttingPrice).reduce(BigDecimal::add).orElse(BigDecimal.ZERO));
            }
            batchAddList.add(tmpAdd);
        });
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.remove(new LambdaQueryWrapper<CuttingPriceMaintain>().eq(CuttingPriceMaintain::getMonth, batchAddList.get(0).getMonth()));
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
    public void exportExcelTemplate(CuttingPriceMaintainQueryDto queryDto, HttpServletResponse response) {
        if (StrUtil.isBlank(queryDto.getMonth())) {
            throw new CheckedException("月份不能为空");
        }
        LocalDate selectParam = LocalDateTimeUtil.parseDate(queryDto.getMonth(), "yyyy-MM");
        LocalDateTime startTime = selectParam.withDayOfMonth(1).atTime(0,0,0);
        LocalDateTime endTime = selectParam.withDayOfMonth(selectParam.lengthOfMonth()).atTime(23,59,59);
        List<String> modelCodeList = getModelCodeList(startTime, endTime);
        List<EasyPoiCuttingPriceMaintainVo> exportTemplate = new ArrayList<>();
        for (String modelCode : modelCodeList) {
            EasyPoiCuttingPriceMaintainVo tmpVo = new EasyPoiCuttingPriceMaintainVo();
            tmpVo.setModelCode(modelCode);
            tmpVo.setMonth(queryDto.getMonth());
            exportTemplate.add(tmpVo);
        }
        ExportParams params = new ExportParams();
        params.setSheetName(LocalDate.now() + "裁剪单价维护模板");
        params.setTitle(LocalDate.now() + "裁剪单价维护模板");
        Workbook sheets = ExcelExportUtil.exportExcel(params, EasyPoiCuttingPriceMaintainVo.class, exportTemplate);
        // 设置响应头
        String fileName = LocalDateTimeUtil.format(LocalDate.now(), "yyyyMMdd") + "裁剪单价维护模板" + ".xlsx";
        response.setContentType("application/vnd.ms-excel");
        log.info("response Header" + response.getHeader("Content-Disposition"));
        // 将工作簿写入响应输出流
        try {
            response.setHeader("Content-Disposition", "attachment;filename="+ URLEncoder.encode(fileName, StandardCharsets.UTF_8));
            sheets.write(response.getOutputStream());
            sheets.close();
        } catch (IOException e) {
            log.error(e.getMessage(), e);
            throw new ServiceException(e.getMessage());
        }
    }

    private String cleanHeaderValue(String value) {
        // 移除所有 ASCII 控制字符
        return value.replaceAll("[\\p{Cntrl}]", "");
    }

    private List<String> getModelCodeList(LocalDateTime startTime, LocalDateTime endTime) {
        List<String> modelCodeList = commonLogic.getAnalysisModelCodeList(startTime, endTime);
        List<CuttingPriceMaintain> cuttingPriceMaintains = biz.queryList(CuttingPriceMaintainQueryDto.builder().modelCodeList(modelCodeList).build());
        List<String> concateModelCodeList = null;
        if (CollUtil.isNotEmpty(cuttingPriceMaintains)) {
            concateModelCodeList = cuttingPriceMaintains.stream().map(CuttingPriceMaintain::getModelCode).distinct().toList();
            List<String> finalConcateModelCodeList = concateModelCodeList;
            modelCodeList = modelCodeList.stream().filter(i->!finalConcateModelCodeList.contains(i)).toList();
            if (CollUtil.isEmpty(modelCodeList)) {
                throw new CheckedException("当月工价创建没有新增的款");
            }
        }
        return modelCodeList;
    }


}
