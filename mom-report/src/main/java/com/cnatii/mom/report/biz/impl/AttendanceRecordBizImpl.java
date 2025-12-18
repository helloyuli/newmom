package com.cnatii.mom.report.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.report.dto.add.AttendanceRecordAddDto;
import com.cnatii.mom.common.report.dto.modify.AttendanceRecordModifyDto;
import com.cnatii.mom.common.report.dto.query.AttendanceRecordQueryDto;
import com.cnatii.mom.common.report.dto.view.AttendanceRecordViewDto;
import com.cnatii.mom.common.system.dto.query.SystemAppWhiteQueryDto;
import com.cnatii.mom.report.biz.AttendanceRecordBiz;
import com.cnatii.mom.report.dao.AttendanceRecordDao;
import com.cnatii.mom.report.entity.AttendanceRecord;
import com.cnatii.mom.report.mapper.AttendanceRecordMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
public class AttendanceRecordBizImpl extends ServiceImpl<AttendanceRecordDao, AttendanceRecord> implements AttendanceRecordBiz {

    private final AttendanceRecordDao dao;

    @Autowired(required = false)
    public AttendanceRecordBizImpl(AttendanceRecordDao dao) {
        this.dao = dao;
    }


    /**
     * 新增人力考勤表信息
     *
     * @param addAttendanceRecordDto 新增人力考勤表信息
     * @return 新增人力考勤表信息
     */
    @Override
    public Boolean add(AttendanceRecordAddDto addAttendanceRecordDto) {
        AttendanceRecord info = AttendanceRecordMapper.INSTANCE.addDto2Entity(addAttendanceRecordDto);
        if (addAttendanceRecordDto.getIsAutoFillSpecial() != null && addAttendanceRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addAttendanceRecordDto.getIsAutoFill() != null && addAttendanceRecordDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
        info.setName(StringUtils.defaultString(info.getName()));
        info.setMonth(StringUtils.defaultString(info.getMonth()));
        info.setMarkCategory(StringUtils.defaultString(info.getMarkCategory()));
        info.setGender(StringUtils.defaultString(info.getGender()));
        info.setDepartmentFullName(StringUtils.defaultString(info.getDepartmentFullName()));
        info.setDepartment(StringUtils.defaultString(info.getDepartment()));
        info.setTitle(StringUtils.defaultString(info.getTitle()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增人力考勤表信息
     *
     * @param addAttendanceRecordDtoList 批量新增人力考勤表信息
     * @return 批量新增人力考勤表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<AttendanceRecordAddDto> addAttendanceRecordDtoList) {
        List<AttendanceRecord> infoList = AttendanceRecordMapper.INSTANCE.addDtoList2Entity(addAttendanceRecordDtoList);
        if (addAttendanceRecordDtoList.get(0).getIsAutoFill() != null && addAttendanceRecordDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addAttendanceRecordDtoList.get(0).getIsAutoFillSpecial() != null && addAttendanceRecordDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (AttendanceRecord info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setWorkNo(StringUtils.defaultString(info.getWorkNo()));
            info.setName(StringUtils.defaultString(info.getName()));
            info.setMonth(StringUtils.defaultString(info.getMonth()));
            info.setMarkCategory(StringUtils.defaultString(info.getMarkCategory()));
            info.setGender(StringUtils.defaultString(info.getGender()));
            info.setDepartmentFullName(StringUtils.defaultString(info.getDepartmentFullName()));
            info.setDepartment(StringUtils.defaultString(info.getDepartment()));
            info.setTitle(StringUtils.defaultString(info.getTitle()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新人力考勤表信息
     *
     * @param modifyAttendanceRecordDto 更新人力考勤表信息
     * @return 更新人力考勤表信息
     */
    @Override
    public Boolean update(AttendanceRecordModifyDto modifyAttendanceRecordDto) {
        AttendanceRecord info = AttendanceRecordMapper.INSTANCE.modifyDto2Entity(modifyAttendanceRecordDto);
        if (modifyAttendanceRecordDto.getIsAutoFillSpecial() != null && modifyAttendanceRecordDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyAttendanceRecordDto.getIsAutoFill() != null && modifyAttendanceRecordDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<AttendanceRecord> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(AttendanceRecord::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除人力考勤表信息
     *
     * @param id 人力考勤表Id
     * @return 删除人力考勤表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<AttendanceRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AttendanceRecord::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询人力考勤表 信息
     *
     * @param queryAttendanceRecordDto 查询人力考勤表dto
     * @return 人力考勤表 信息
     */
    @Override
    public AttendanceRecord queryByModel(AttendanceRecordQueryDto queryAttendanceRecordDto) {
        QueryWrapper<AttendanceRecord> queryWrapper = buildQueryWrapper(queryAttendanceRecordDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据人力考勤表ID查询人力考勤表信息
     *
     * @param id 人力考勤表ID
     * @return 根据人力考勤表ID查询人力考勤表信息
     */
    @Override
    public AttendanceRecord queryById(String id) {
        QueryWrapper<AttendanceRecord> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(AttendanceRecord::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询人力考勤表列表（不分页）
     *
     * @param queryAttendanceRecordDto 查询人力考勤表dto
     * @return 人力考勤表列表
     */
    @Override
    public List<AttendanceRecord> queryList(AttendanceRecordQueryDto queryAttendanceRecordDto) {

        // 1、查询人力考勤表列表信息
        return dao.selectList(buildQueryWrapper(queryAttendanceRecordDto));
    }


    /**
     * 分页查询人力考勤表列表
     *
     * @param queryAttendanceRecordDto 查询人力考勤表dto
     * @return 人力考勤表列表
     */
    @Override
    public PageInfo<AttendanceRecordViewDto> queryAttendanceRecordPage(AttendanceRecordQueryDto queryAttendanceRecordDto) {
        if (queryAttendanceRecordDto.getIndex() != null && queryAttendanceRecordDto.getSize() != null) {
            PageHelper.startPage(queryAttendanceRecordDto.getIndex(), queryAttendanceRecordDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询人力考勤表列表信息
        List<AttendanceRecord> infoList = dao.selectList(buildQueryWrapper(queryAttendanceRecordDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<AttendanceRecord> srcPageInfo = new PageInfo<>(infoList);

        return AttendanceRecordMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询条件信息
     *
     * @param queryDto 查询dto
     * @return 查询条件
     */
    private QueryWrapper<AttendanceRecord> buildQueryWrapper(AttendanceRecordQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }

}
