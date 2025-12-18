package com.cnatii.mom.report.service.impl;


import cn.afterturn.easypoi.excel.ExcelImportUtil;
import cn.afterturn.easypoi.excel.entity.ImportParams;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.exception.CheckedException;
import com.cnatii.mom.common.excel.utils.ExcelUtil;
import com.cnatii.mom.common.report.dto.add.AttendanceRecordAddDto;
import com.cnatii.mom.common.report.dto.modify.AttendanceRecordModifyDto;
import com.cnatii.mom.common.report.dto.query.AttendanceRecordQueryDto;
import com.cnatii.mom.report.biz.AttendanceRecordBiz;
import com.cnatii.mom.report.entity.AttendanceRecord;
import com.cnatii.mom.report.mapper.AttendanceRecordMapper;
import com.cnatii.mom.report.service.AttendanceRecordService;
import com.cnatii.mom.report.vo.input.poi.EasyPoiAttendanceRecord;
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
 * 人力考勤表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Service
public class AttendanceRecordServiceImpl implements AttendanceRecordService {

    @Resource
    private AttendanceRecordBiz biz;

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
        List<EasyPoiAttendanceRecord> importList ;
        try {
            importList = ExcelImportUtil.importExcel(fileStream, EasyPoiAttendanceRecord.class, params);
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
        //查询当前导入日期下有没有数据,先删后插
        List<AttendanceRecord> attendanceRecords = biz.queryList(AttendanceRecordQueryDto.builder().importDate(importDate).build());
        if (CollUtil.isNotEmpty(attendanceRecords)) {
            biz.removeBatchByIds(attendanceRecords);
        }
        List<AttendanceRecordAddDto> batchAddList = AttendanceRecordMapper.INSTANCE.easyPoiList2AddList(importList);
        for (AttendanceRecordAddDto attendanceRecordAddDto : batchAddList) {
            attendanceRecordAddDto.setWorkNoName(attendanceRecordAddDto.getWorkNo() + attendanceRecordAddDto.getName());
            attendanceRecordAddDto.setImportDate(importDate);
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
    public void exportExcel(AttendanceRecordQueryDto queryDto, HttpServletResponse response) {
        List<AttendanceRecord> employeeAwardPenalties = biz.queryList(queryDto);
        if (CollUtil.isEmpty(employeeAwardPenalties)) {
            throw new CheckedException("没有数据可以导出");
        }
        List<EasyPoiAttendanceRecord> exportList = AttendanceRecordMapper.INSTANCE.entityList2EasyPoiList(employeeAwardPenalties);
        ExcelUtil.exportExcel(exportList, LocalDate.now() + "人力考勤表", EasyPoiAttendanceRecord.class, response);
    }

    /**
     * 更新记录
     *
     * @param modifyDto 修改数据
     */
    @Override
    public void update(AttendanceRecordModifyDto modifyDto) {
        AttendanceRecord attendanceRecord = biz.queryById(modifyDto.getId());
        if (!StrUtil.equals(modifyDto.getName(), attendanceRecord.getName()) || !StrUtil.equals(modifyDto.getWorkNo() , attendanceRecord.getWorkNo())) {
            modifyDto.setWorkNoName(modifyDto.getWorkNo() + modifyDto.getName());
        }
        biz.update(modifyDto);
    }
}
