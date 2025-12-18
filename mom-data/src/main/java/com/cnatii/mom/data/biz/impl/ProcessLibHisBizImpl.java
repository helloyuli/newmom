package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataProcessLibHisAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibHisModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibHisQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibHisViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.ProcessLibHisBiz;
import com.cnatii.mom.data.dao.ProcessLibHisDao;
import com.cnatii.mom.data.entity.ProcessLibHis;
import com.cnatii.mom.data.mapper.ProcessLibHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工序库历史表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class ProcessLibHisBizImpl extends ServiceImpl<ProcessLibHisDao, ProcessLibHis> implements ProcessLibHisBiz {

    private final ProcessLibHisDao dao;

    @Autowired(required = false)
    public ProcessLibHisBizImpl(ProcessLibHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工序库历史表信息
     *
     * @param addProcessLibHisDto 新增工序库历史表信息
     * @return 新增工序库历史表信息
     */
    @Override
    public String add(DataProcessLibHisAddDto addProcessLibHisDto) {
        ProcessLibHis info = ProcessLibHisMapper.INSTANCE.addDto2Entity(addProcessLibHisDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setMachineType(StringUtils.defaultString(info.getMachineType()));
        info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
        info.setProcessLevel(StringUtils.defaultString(info.getProcessLevel()));


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增工序库历史表信息
     *
     * @param addProcessLibHisDtoList 批量新增工序库历史表信息
     * @return 批量新增工序库历史表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataProcessLibHisAddDto> addProcessLibHisDtoList) {
        List<ProcessLibHis> infoList = ProcessLibHisMapper.INSTANCE.addDtoList2Entity(addProcessLibHisDtoList);

        int size = infoList.size();
        int count = 0;
        for (ProcessLibHis info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setMachineType(StringUtils.defaultString(info.getMachineType()));
            info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
            info.setProcessLevel(StringUtils.defaultString(info.getProcessLevel()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新工序库历史表信息
     *
     * @param modifyProcessLibHisDto 更新工序库历史表信息
     * @return 更新工序库历史表信息
     */
    @Override
    public Boolean update(DataProcessLibHisModifyDto modifyProcessLibHisDto) {
        ProcessLibHis info = ProcessLibHisMapper.INSTANCE.modifyDto2Entity(modifyProcessLibHisDto);


        UpdateWrapper<ProcessLibHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcessLibHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工序库历史表信息
     *
     * @param id 工序库历史表Id
     * @return 删除工序库历史表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcessLibHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessLibHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工序库历史表 信息
     *
     * @param queryProcessLibHisDto 查询工序库历史表dto
     * @return 工序库历史表 信息
     */
    @Override
    public ProcessLibHis queryByModel(DataProcessLibHisQueryDto queryProcessLibHisDto) {
        QueryWrapper<ProcessLibHis> queryWrapper = buildQueryWrapper(queryProcessLibHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工序库历史表ID查询工序库历史表信息
     *
     * @param id 工序库历史表ID
     * @return 根据工序库历史表ID查询工序库历史表信息
     */
    @Override
    public ProcessLibHis queryById(String id) {
        QueryWrapper<ProcessLibHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessLibHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工序库历史表列表（不分页）
     *
     * @param queryProcessLibHisDto 查询工序库历史表dto
     * @return 工序库历史表列表
     */
    @Override
    public List<ProcessLibHis> queryList(DataProcessLibHisQueryDto queryProcessLibHisDto) {

        // 1、查询工序库历史表列表信息
        return dao.selectList(buildQueryWrapper(queryProcessLibHisDto));
    }


    /**
     * 分页查询工序库历史表列表
     *
     * @param queryProcessLibHisDto 查询工序库历史表dto
     * @return 工序库历史表列表
     */
    @Override
    public PageInfo<DataProcessLibHisViewDto> queryProcessLibHisPage(DataProcessLibHisQueryDto queryProcessLibHisDto) {
        if (queryProcessLibHisDto.getIndex() != null && queryProcessLibHisDto.getSize() != null) {
            PageHelper.startPage(queryProcessLibHisDto.getIndex(), queryProcessLibHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工序库历史表列表信息
        List<ProcessLibHis> infoList = dao.selectList(buildQueryWrapper(queryProcessLibHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcessLibHis> srcPageInfo = new PageInfo<>(infoList);

        return ProcessLibHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工序库历史表条件信息
     *
     * @param queryProcessLibHisDto 查询工序库历史表dto
     * @return 查询工序库历史表条件
     */
    private QueryWrapper<ProcessLibHis> buildQueryWrapper(DataProcessLibHisQueryDto queryProcessLibHisDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryProcessLibHisDto);
    }
}
