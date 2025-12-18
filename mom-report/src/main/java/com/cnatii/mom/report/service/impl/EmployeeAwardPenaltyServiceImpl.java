package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.report.dto.add.EmployeeAwardPenaltyAddDto;
import com.cnatii.mom.common.report.dto.modify.EmployeeAwardPenaltyModifyDto;
import com.cnatii.mom.common.report.dto.query.EmployeeAwardPenaltyQueryDto;
import com.cnatii.mom.report.biz.EmployeeAwardPenaltyBiz;
import com.cnatii.mom.report.entity.EmployeeAwardPenalty;
import com.cnatii.mom.report.mapper.EmployeeAwardPenaltyMapper;
import com.cnatii.mom.report.service.EmployeeAwardPenaltyService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiEmployeeAwardPenalty;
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
 * 员工奖罚表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class EmployeeAwardPenaltyServiceImpl implements EmployeeAwardPenaltyService {

    @Resource
    private EmployeeAwardPenaltyBiz biz;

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
        List<EasyPoiEmployeeAwardPenalty> importList ;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiEmployeeAwardPenalty.class, params);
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
        List<EmployeeAwardPenalty> employeeAwardPenalties = biz.queryList(EmployeeAwardPenaltyQueryDto.builder().importDate(importDate).build());
        if (CollUtil.isNotEmpty(employeeAwardPenalties)) {
            biz.removeBatchByIds(employeeAwardPenalties);
        }
        List<EmployeeAwardPenaltyAddDto> batchAddList = EmployeeAwardPenaltyMapper.INSTANCE.easyPoiList2AddList(importList);
        for (EmployeeAwardPenaltyAddDto employeeAwardPenaltyAddDto : batchAddList) {
            employeeAwardPenaltyAddDto.setWorkNoName(employeeAwardPenaltyAddDto.getWorkNo() + employeeAwardPenaltyAddDto.getName());
            employeeAwardPenaltyAddDto.setImportDate(importDate);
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
    public void exportExcel(EmployeeAwardPenaltyQueryDto queryDto, HttpServletResponse response) {
        List<EmployeeAwardPenalty> employeeAwardPenalties = biz.queryList(queryDto);
        if (CollUtil.isEmpty(employeeAwardPenalties)) {
            throw new CheckedException("没有数据可以导出");
        }
        List<EasyPoiEmployeeAwardPenalty> exportList = EmployeeAwardPenaltyMapper.INSTANCE.entityList2EasyPoiList(employeeAwardPenalties);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "员工奖罚表", EasyPoiEmployeeAwardPenalty.class, response);
    }

    /**
     * 更新记录
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void update(EmployeeAwardPenaltyModifyDto modifyDto) {
        EmployeeAwardPenalty employeeAwardPenalty = biz.queryById(modifyDto.getId());
        if (!StrUtil.equals(modifyDto.getName(), employeeAwardPenalty.getName()) || !StrUtil.equals(modifyDto.getWorkNo() , employeeAwardPenalty.getWorkNo())) {
            modifyDto.setWorkNoName(modifyDto.getWorkNo() + modifyDto.getName());
        }

        biz.update(modifyDto);
    }
}
