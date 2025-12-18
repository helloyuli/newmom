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
import com.cnatii.mom.common.product.client.ModelAnalysisArticleStatusClient;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisArticleStatusQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisArticleStatusViewDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisProcessViewDto;
import com.cnatii.mom.common.report.dto.add.OutsidePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.query.OutsidePriceMaintainQueryDto;
import com.cnatii.mom.report.biz.OutsidePriceMaintainBiz;
import com.cnatii.mom.report.entity.OutsidePriceMaintain;
import com.cnatii.mom.report.mapper.OutsidePriceMaintainMapper;
import com.cnatii.mom.report.service.OutsidePriceMaintainService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiOutsidePriceMaintainVo;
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
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 线外工序单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Slf4j
@Service
public class OutsidePriceMaintainServiceImpl implements OutsidePriceMaintainService {

    @Resource
    private OutsidePriceMaintainBiz biz;

    @Resource
    private ModelAnalysisArticleStatusClient modelAnalysisArticleStatusClient;

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(OutsidePriceMaintainQueryDto queryDto, HttpServletResponse response) {
        List<OutsidePriceMaintain> exportList = biz.queryList(queryDto);
        if (CollUtil.isEmpty(exportList)) {
            throw new CheckedException("没有可以导出得数据");
        }
        List<EasyPoiOutsidePriceMaintainVo> exportListVo = OutsidePriceMaintainMapper.INSTANCE.entityList2PoiList(exportList);
        ExcelUtil.exportExcel(exportListVo, LocalDate.now() + "验片单价维护表", EasyPoiOutsidePriceMaintainVo.class, response);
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
//        params.setLastOfInvalidRow(1);
        List<EasyPoiOutsidePriceMaintainVo> importList = null;
        try {
            importList = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiOutsidePriceMaintainVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入失败");
        }
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入得数据");
        }
        importList = importList.stream().filter(i->StrUtil.isNotBlank(i.getModelCode())).toList();
        if (CollUtil.isEmpty(importList)) {
            throw new CheckedException("没有可以导入得数据");
        }
        //整理数据，因为存在合并得单元格
//        EasyPoiOutsidePriceMaintainVo firstVo = importList.get(0);
//        for (int i = 0; i < importList.size(); i++) {
//            if (i != 0) {
//                importList.get(i).setMonth(firstVo.getMonth());
//                importList.get(i).setModelCode(firstVo.getModelCode());
//                importList.get(i).setWorkshopName(firstVo.getWorkshopName());
//            }
//        }
        //内外套装款号统一
        for (EasyPoiOutsidePriceMaintainVo tmpImportVo : importList) {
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
        List<OutsidePriceMaintainAddDto> batchAddList = new ArrayList<>();
        importList.stream().collect(Collectors.groupingBy(i->i.getModelCode() + i.getWorkshopName() + i.getProcessCode())).forEach((param, tmpList)->{
            OutsidePriceMaintainAddDto tmpAdd = OutsidePriceMaintainMapper.INSTANCE.poi2AddDto(tmpList.get(0));
            if (tmpList.size() > 1) {
                tmpAdd.setAutomatedMachineLaborPrice(tmpList.stream().map(EasyPoiOutsidePriceMaintainVo::getAutomatedMachineLaborPrice).reduce(BigDecimal::add).orElse(BigDecimal.ZERO));
            }
            batchAddList.add(tmpAdd);
        });
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.remove(new LambdaQueryWrapper<OutsidePriceMaintain>().eq(OutsidePriceMaintain::getMonth, batchAddList.get(0).getMonth()));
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
    public void exportExcelTemplate(OutsidePriceMaintainQueryDto queryDto, HttpServletResponse response) {
        if (StrUtil.isBlank(queryDto.getMonth())) {
            throw new CheckedException("月份不能为空");
        }
        LocalDate selectParam = LocalDateTimeUtil.parseDate(queryDto.getMonth(), "yyyy-MM");
        LocalDateTime startTime = selectParam.withDayOfMonth(1).atTime(0,0,0);
        LocalDateTime endTime = selectParam.withDayOfMonth(selectParam.lengthOfMonth()).atTime(23,59,59);
        //第一次查出所有符合的数据
        List<ModelAnalysisArticleStatusViewDto> analysisList = modelAnalysisArticleStatusClient
                .queryList(ModelAnalysisArticleStatusQueryDto.builder().startCreateTime(startTime)
                        .endCreateTime(endTime).build());
        if (CollUtil.isEmpty(analysisList)) {
            throw new CheckedException("当月工价创建没有新增的款");
        }
        //筛选出最早时间的货号数据
        List<ModelAnalysisArticleStatusViewDto> afterList = new ArrayList<>();
        analysisList.stream().collect(Collectors.groupingBy(ModelAnalysisArticleStatusViewDto::getModelCode)).forEach((modelCode, tmpList)->{
            afterList.add(tmpList.stream().min(Comparator.comparing(ModelAnalysisArticleStatusViewDto::getCreateTime)).orElse(null));
        });
        //工段列表
        List<ModelAnalysisProcessViewDto> processList = afterList.stream().flatMap(i -> i.getProcessList().stream()).toList();
        List<String> workshopNameList = null;
        if (CollUtil.isNotEmpty(processList)) {
            workshopNameList = processList.stream().map(ModelAnalysisProcessViewDto::getWorkshopName).distinct().toList();
        }
        //款号列表
        List<String> checkModelCodeList = afterList.stream().map(ModelAnalysisArticleStatusViewDto::getModelCode).distinct().toList();
        //查询其他月份已有数据
        List<OutsidePriceMaintain> outsidePriceMaintains = biz.queryList(OutsidePriceMaintainQueryDto.builder()
                .modelCodeList(checkModelCodeList).workShopNameList(workshopNameList).build());
        List<String> checkWorkshopList = null;
        if (CollUtil.isNotEmpty(outsidePriceMaintains)) {
            checkWorkshopList = outsidePriceMaintains.stream().map(i -> i.getModelCode() + i.getWorkshopName()).distinct().toList();
        }
        List<EasyPoiOutsidePriceMaintainVo> exportList = new ArrayList<>();
        for (ModelAnalysisArticleStatusViewDto statusViewDto : afterList) {
            if (CollUtil.isNotEmpty(statusViewDto.getProcessList())) {
                for (ModelAnalysisProcessViewDto viewDto : statusViewDto.getProcessList()) {
                    if (CollUtil.isNotEmpty(checkWorkshopList) && checkWorkshopList.contains(statusViewDto.getModelCode() + viewDto.getWorkshopName())) {
                        continue;
                    }
                    EasyPoiOutsidePriceMaintainVo tmpVo = new EasyPoiOutsidePriceMaintainVo();
                    tmpVo.setMonth(queryDto.getMonth());
                    tmpVo.setModelCode(statusViewDto.getModelCode());
                    tmpVo.setWorkshopName(viewDto.getWorkshopName());
                    tmpVo.setProcessCode(viewDto.getProcessCode());
                    tmpVo.setWorkshopMemo(viewDto.getProcessName());
                    exportList.add(tmpVo);
                }
            }
        }
        ExportParams params = new ExportParams();
        params.setSheetName(LocalDate.now() + "线外单价维护模板");
        params.setTitle(LocalDate.now() + "线外单价维护模板");
        Workbook sheets = ExcelExportUtil.exportExcel(params, EasyPoiOutsidePriceMaintainVo.class, exportList);
        // 设置响应头
        String fileName = LocalDateTimeUtil.format(LocalDate.now(), "yyyyMMdd") + "线外单价维护模板" + ".xlsx";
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

}
