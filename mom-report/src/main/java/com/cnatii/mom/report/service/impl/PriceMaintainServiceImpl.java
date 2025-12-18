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
import com.cnatii.mom.common.report.dto.add.PriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.query.PriceMaintainQueryDto;
import com.cnatii.mom.report.biz.PriceMaintainBiz;
import com.cnatii.mom.report.entity.PriceMaintain;
import com.cnatii.mom.report.mapper.PriceMaintainMapper;
import com.cnatii.mom.report.service.PriceMaintainService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiPriceMaintainVo;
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
 * 验片单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@Service
public class PriceMaintainServiceImpl implements PriceMaintainService {

    @Resource
    private PriceMaintainBiz biz;

    @Resource
    private CommonLogic commonLogic;

    /**
     * 导入excel
     *
     * @param file 文件
     */
    @Override
    public void importExcel(MultipartFile file){
        ImportParams params = new ImportParams();
        params.setTitleRows(1);
        List<EasyPoiPriceMaintainVo> importList;
        try {
            importList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiPriceMaintainVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入失败");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入的数据");
        }
        importList = importList.stream().filter(i->StrUtil.isNotBlank(i.getModelCode())).toList();
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入得数据");
        }
        //内外套装款号统一
        for (EasyPoiPriceMaintainVo tmpImportVo : importList) {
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
        List<PriceMaintainAddDto> batchAddList = new ArrayList<>();
        importList.stream().collect(Collectors.groupingBy(EasyPoiPriceMaintainVo::getModelCode)).forEach((modelCode, tmpList)->{
            PriceMaintainAddDto tmpAdd = PriceMaintainMapper.INSTANCE.poi2AddDto(tmpList.get(0));
            if (tmpList.size() > 1) {
                tmpAdd.setUnitPriceOfInspectedPieces(tmpList.stream().map(EasyPoiPriceMaintainVo::getUnitPriceOfInspectedPieces).reduce(BigDecimal::add).orElse(BigDecimal.ZERO));
            }
            batchAddList.add(tmpAdd);
        });
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.remove(new LambdaQueryWrapper<PriceMaintain>().eq(PriceMaintain::getMonth, batchAddList.get(0).getMonth()));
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
    public void exportExcel(PriceMaintainQueryDto queryDto, HttpServletResponse response) {
        List<PriceMaintain> priceMaintains = biz.queryList(queryDto);
        if (CollUtil.isEmpty(priceMaintains)) {
            throw new CheckedException("没有可以导出得数据");
        }
        List<EasyPoiPriceMaintainVo> exportList = PriceMaintainMapper.INSTANCE.entityList2EasyPoiList(priceMaintains);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "验片单价维护表", EasyPoiPriceMaintainVo.class, response);
    }

    /**
     * 导出excel模板
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcelTemplate(PriceMaintainQueryDto queryDto, HttpServletResponse response) {
        if (StrUtil.isBlank(queryDto.getMonth())) {
            throw new CheckedException("月份不能为空");
        }
        LocalDate selectParam = LocalDateTimeUtil.parseDate(queryDto.getMonth(), "yyyy-MM");
        LocalDateTime startTime = selectParam.withDayOfMonth(1).atTime(0,0,0);
        LocalDateTime endTime = selectParam.withDayOfMonth(selectParam.lengthOfMonth()).atTime(23,59,59);
        List<String> modelCodeList = getModelCodeList(startTime, endTime);
        List<EasyPoiPriceMaintainVo> exportTemplate = new ArrayList<>();
        for (String modelCode : modelCodeList) {
            EasyPoiPriceMaintainVo tmpVo = new EasyPoiPriceMaintainVo();
            tmpVo.setModelCode(modelCode);
            tmpVo.setMonth(queryDto.getMonth());
            exportTemplate.add(tmpVo);
        }
        ExportParams params = new ExportParams();
        params.setSheetName(LocalDate.now() + "验片单价维护模板");
        params.setTitle(LocalDate.now() + "验片单价维护模板");
        Workbook sheets = ExcelExportUtil.exportExcel(params, EasyPoiPriceMaintainVo.class, exportTemplate);
        // 设置响应头
        String fileName = LocalDateTimeUtil.format(LocalDate.now(), "yyyyMMdd") + "验片单价维护模板" + ".xlsx";
        response.setContentType("application/vnd.ms-excel");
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


    private List<String> getModelCodeList(LocalDateTime startTime, LocalDateTime endTime) {
        List<String> modelCodeList = commonLogic.getAnalysisModelCodeList(startTime, endTime);
        List<PriceMaintain> priceMaintainList = biz.queryList(PriceMaintainQueryDto.builder().modelCodeList(modelCodeList).build());
        List<String> concateModelCodeList = null;
        if (CollUtil.isNotEmpty(priceMaintainList)) {
            concateModelCodeList = priceMaintainList.stream().map(PriceMaintain::getModelCode).distinct().toList();
            List<String> finalConcateModelCodeList = concateModelCodeList;
            modelCodeList = modelCodeList.stream().filter(i->!finalConcateModelCodeList.contains(i)).toList();
            if (CollUtil.isEmpty(modelCodeList)) {
                throw new CheckedException("当月工价创建没有新增的款");
            }
        }
        return modelCodeList;
    }

}
