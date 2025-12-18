package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.report.dto.add.SalaryDetailAddDto;
import com.cnatii.mom.common.report.dto.modify.SalaryDetailModifyDto;
import com.cnatii.mom.common.report.dto.query.SalaryDetailQueryDto;
import com.cnatii.mom.report.biz.SalaryDetailBiz;
import com.cnatii.mom.report.entity.SalaryDetail;
import com.cnatii.mom.report.mapper.SalaryDetailMapper;
import com.cnatii.mom.report.service.SalaryDetailService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiSalaryDetailVo;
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
 * 财务工资表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class SalaryDetailServiceImpl implements SalaryDetailService {

    @Resource
    private SalaryDetailBiz salaryDetailBiz;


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
        List<EasyPoiSalaryDetailVo> importList ;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiSalaryDetailVo.class, params);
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
        List<SalaryDetail> salaryDetails = salaryDetailBiz.queryList(SalaryDetailQueryDto.builder().importDate(importDate).build());
        if (CollUtil.isNotEmpty(salaryDetails)) {
            salaryDetailBiz.removeBatchByIds(salaryDetails);
        }
        List<SalaryDetailAddDto> batchAddList = SalaryDetailMapper.INSTANCE.easyPoiList2AddList(importList);
        for (SalaryDetailAddDto salaryDetailAddDto : batchAddList) {
            salaryDetailAddDto.setWorkNoName(salaryDetailAddDto.getWorkNo() + salaryDetailAddDto.getName());
            salaryDetailAddDto.setImportDate(importDate);
        }

        salaryDetailBiz.batchAdd(batchAddList);
    }

    /**
     * 导出excel
     *
     * @param queryDto 查询dto
     * @param response 响应
     */
    @Override
    public void exportExcel(SalaryDetailQueryDto queryDto, HttpServletResponse response) {
        List<SalaryDetail> salaryDetails = salaryDetailBiz.queryList(queryDto);
        if (CollUtil.isEmpty(salaryDetails)) {
            throw new CheckedException("没有数据可以导出");
        }
        List<EasyPoiSalaryDetailVo> exportList = SalaryDetailMapper.INSTANCE.entityList2EasyPoiList(salaryDetails);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "财务工资表", EasyPoiSalaryDetailVo.class, response);
    }

    /**
     * 更新记录
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void update(SalaryDetailModifyDto modifyDto) {
        SalaryDetail salaryDetail = salaryDetailBiz.queryById(modifyDto.getId());
        if (!StrUtil.equals(modifyDto.getName(), salaryDetail.getName()) || !StrUtil.equals(modifyDto.getWorkNo(), salaryDetail.getWorkNo())) {
            modifyDto.setWorkNoName(modifyDto.getWorkNo() + modifyDto.getName());
        }
        salaryDetailBiz.update(modifyDto);
    }
}
