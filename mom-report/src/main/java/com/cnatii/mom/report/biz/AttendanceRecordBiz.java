package com.cnatii.mom.report.biz;

import com.cnatii.mom.report.entity.AttendanceRecord;
import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.report.dto.add.AttendanceRecordAddDto;
import com.cnatii.mom.common.report.dto.modify.AttendanceRecordModifyDto;
import com.cnatii.mom.common.report.dto.query.AttendanceRecordQueryDto;
import com.cnatii.mom.common.report.dto.view.AttendanceRecordViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * <p>
 * 人力考勤表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
public interface AttendanceRecordBiz extends IService<AttendanceRecord> {

        /**
         * 新增人力考勤表信息
         *
         * @param addAttendanceRecordDto 新增人力考勤表信息
         * @return 新增人力考勤表信息
         */
        Boolean add(AttendanceRecordAddDto addAttendanceRecordDto);


        /**
         * 批量新增人力考勤表信息
         *
         * @param addAttendanceRecordDtoList 批量新增人力考勤表信息
         * @return 批量新增人力考勤表信息
         */
        Boolean batchAdd(List<AttendanceRecordAddDto> addAttendanceRecordDtoList);


        /**
         * 更新人力考勤表信息
         *
         * @param modifyAttendanceRecordDto 更新人力考勤表信息
         * @return 更新人力考勤表信息
         */
        Boolean update(AttendanceRecordModifyDto modifyAttendanceRecordDto);


        /**
         * 删除人力考勤表信息
         *
         * @param id 人力考勤表Id
         * @return 删除人力考勤表信息
         */
        Boolean delete(String id);


        /**
         * 根据人力考勤表ID查询人力考勤表信息
         *
         * @param id 人力考勤表ID
         * @return 根据人力考勤表ID查询人力考勤表信息
         */
    AttendanceRecord queryById(String id);


        /**
         * 根据条件查询人力考勤表 信息
         *
         * @param queryAttendanceRecordDto 查询人力考勤表dto
         * @return 人力考勤表 信息
         */
    AttendanceRecord queryByModel(AttendanceRecordQueryDto queryAttendanceRecordDto);


        /**
         * 查询人力考勤表列表（不分页）
         *
         * @param queryAttendanceRecordDto 查询人力考勤表dto
         * @return 人力考勤表列表
         */
        List<AttendanceRecord> queryList(AttendanceRecordQueryDto queryAttendanceRecordDto);


        /**
         * 分页查询人力考勤表列表
         *
         * @param queryAttendanceRecordDto 查询人力考勤表dto
         * @return 人力考勤表列表
         */
        PageInfo<AttendanceRecordViewDto> queryAttendanceRecordPage(AttendanceRecordQueryDto queryAttendanceRecordDto);

        }
