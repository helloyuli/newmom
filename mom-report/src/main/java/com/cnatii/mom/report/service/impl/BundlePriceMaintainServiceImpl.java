package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.enums.report.Suit;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.report.dto.add.BundlePriceMaintainAddDto;
import com.cnatii.mom.common.report.dto.query.BundlePriceMaintainQueryDto;
import com.cnatii.mom.report.biz.BundlePriceMaintainBiz;
import com.cnatii.mom.report.entity.BundlePriceMaintain;
import com.cnatii.mom.report.mapper.BundlePriceMaintainMapper;
import com.cnatii.mom.report.service.BundlePriceMaintainService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiBundlePriceMaintainVo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 车捆条单价维护表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Service
public class BundlePriceMaintainServiceImpl implements BundlePriceMaintainService {

    @Resource
    private BundlePriceMaintainBiz biz;

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(BundlePriceMaintainQueryDto queryDto, HttpServletResponse response) {
        List<BundlePriceMaintain> bundlePriceMaintains = biz.queryList(queryDto);
        if (CollUtil.isEmpty(bundlePriceMaintains)) {
            throw new CheckedException("没有可以导出的数据");
        }
        List<EasyPoiBundlePriceMaintainVo> exportListVo = BundlePriceMaintainMapper.INSTANCE.entityList2PoiList(bundlePriceMaintains);
        ExcelUtil.exportExcel(exportListVo, LocalDate.now() + "车捆条单价维护表", EasyPoiBundlePriceMaintainVo.class, response);
    }

    /**
     * 导入excel
     *
     * @param file 文件
     */
    @Override
    public void importExcel(MultipartFile file) {
        ImportParams params = new ImportParams();
        List<EasyPoiBundlePriceMaintainVo> importExcel;
        try {
            importExcel = ExcelImportUtil.importExcel(file.getInputStream(), EasyPoiBundlePriceMaintainVo.class, params);
        } catch (Exception e) {
            throw new CheckedException("导入失败");
        }
        if (CollUtil.isEmpty(importExcel)) {
            throw new CheckedException("没有可以导入的数据");
        }
        //内外套装款号统一
        for (EasyPoiBundlePriceMaintainVo tmpImportVo : importExcel) {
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
        List<BundlePriceMaintainAddDto> batchAddList = new ArrayList<>();
        importExcel.stream().collect(Collectors.groupingBy(EasyPoiBundlePriceMaintainVo::getModelCode)).forEach((modelCode, tmpList)->{
            BundlePriceMaintainAddDto tmpAdd = BundlePriceMaintainMapper.INSTANCE.poi2AddDto(tmpList.get(0));
            if (tmpList.size() > 1) {
                tmpAdd.setBundlePrice(tmpList.stream().map(EasyPoiBundlePriceMaintainVo::getBundlePrice).reduce(BigDecimal::add).orElse(BigDecimal.ZERO));
            }
            batchAddList.add(tmpAdd);
        });
        if (CollUtil.isNotEmpty(batchAddList)) {
            biz.remove(new LambdaQueryWrapper<BundlePriceMaintain>().eq(BundlePriceMaintain::getMonth, batchAddList.get(0).getMonth()));
            biz.batchAdd(batchAddList);
        }
    }
}
