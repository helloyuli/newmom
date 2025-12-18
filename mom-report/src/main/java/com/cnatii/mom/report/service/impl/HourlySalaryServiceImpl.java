package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.report.dto.add.HourlySalaryAddDto;
import com.cnatii.mom.common.report.dto.modify.HourlySalaryModifyDto;
import com.cnatii.mom.common.report.dto.query.HourlySalaryQueryDto;
import com.cnatii.mom.report.biz.HourlySalaryBiz;
import com.cnatii.mom.report.entity.HourlySalary;
import com.cnatii.mom.report.mapper.HourlySalaryMapper;
import com.cnatii.mom.report.service.HourlySalaryService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiHourlySalary;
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
 * 计时工资表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class HourlySalaryServiceImpl implements HourlySalaryService {

    @Resource
    private HourlySalaryBiz biz;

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
        List<EasyPoiHourlySalary> importList ;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiHourlySalary.class, params);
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
        List<HourlySalary> hourlySalaries = biz.queryList(HourlySalaryQueryDto.builder().importDate(importDate).build());
        if (CollUtil.isNotEmpty(hourlySalaries)) {
            biz.removeBatchByIds(hourlySalaries);
        }
        List<HourlySalaryAddDto> batchAddList = HourlySalaryMapper.INSTANCE.easyPoiList2AddList(importList);
        for (HourlySalaryAddDto hourlySalaryAddDto : batchAddList) {
            hourlySalaryAddDto.setWorkNoName(hourlySalaryAddDto.getWorkNo() + hourlySalaryAddDto.getName());
            hourlySalaryAddDto.setImportDate(importDate);
        }

        biz.batchAdd(batchAddList);
    }

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(HourlySalaryQueryDto queryDto, HttpServletResponse response) {
        List<HourlySalary> hourlySalaries = biz.queryList(queryDto);
        if (CollUtil.isEmpty(hourlySalaries)) {
            throw new CheckedException("没有数据可以导出");
        }
        List<EasyPoiHourlySalary> exportList = HourlySalaryMapper.INSTANCE.entityList2EasyPoiList(hourlySalaries);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "计时工资表", EasyPoiHourlySalary.class, response);
    }

    /**
     * 更新记录
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void update(HourlySalaryModifyDto modifyDto) {
        HourlySalary hourlySalary = biz.queryById(modifyDto.getId());
        if (!StrUtil.equals(hourlySalary.getName(), modifyDto.getName()) || !StrUtil.equals(hourlySalary.getWorkNo(), modifyDto.getWorkNo())) {
            modifyDto.setWorkNoName(modifyDto.getWorkNo() + modifyDto.getName());
        }
        biz.update(modifyDto);
    }
}
