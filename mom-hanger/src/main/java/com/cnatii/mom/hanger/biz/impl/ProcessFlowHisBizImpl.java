package com.cnatii.mom.hanger.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.hanger.dto.add.ProcessFlowHisAddDto;
import com.cnatii.mom.common.hanger.dto.modify.ProcessFlowHisModifyDto;
import com.cnatii.mom.common.hanger.dto.query.ProcessFlowHisQueryDto;
import com.cnatii.mom.common.hanger.dto.view.ProcessFlowHisViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.hanger.biz.ProcessFlowHisBiz;
import com.cnatii.mom.hanger.dao.ProcessFlowHisDao;
import com.cnatii.mom.hanger.entity.ProcessFlowHis;
import com.cnatii.mom.hanger.mapper.ProcessFlowHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式工序流-历史表 服务实现类
 * </p>
 *
 * @author wangy
 * @since 2023-12-14
 */
@Service
public class ProcessFlowHisBizImpl extends ServiceImpl<ProcessFlowHisDao, ProcessFlowHis> implements ProcessFlowHisBiz {

    private final ProcessFlowHisDao dao;

    @Autowired(required = false)
    public ProcessFlowHisBizImpl(ProcessFlowHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式工序流-历史表信息
     *
     * @param addProcessFlowHisDto 新增款式工序流-历史表信息
     * @return 新增款式工序流-历史表信息
     */
    @Override
    public Boolean add(ProcessFlowHisAddDto addProcessFlowHisDto) {
        ProcessFlowHis info = ProcessFlowHisMapper.INSTANCE.addDto2Entity(addProcessFlowHisDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setProcessFlowId(StringUtils.defaultString(info.getProcessFlowId()));
        info.setLogNo(StringUtils.defaultString(info.getLogNo()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setComponentId(StringUtils.defaultString(info.getComponentId()));
        info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setNextComponentProcessId(StringUtils.defaultString(info.getNextComponentProcessId()));
        info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));
        info.setBeforeProcessIdStr(StringUtils.defaultString(info.getBeforeProcessIdStr()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式工序流-历史表信息
     *
     * @param addProcessFlowHisDtoList 批量新增款式工序流-历史表信息
     * @return 批量新增款式工序流-历史表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProcessFlowHisAddDto> addProcessFlowHisDtoList) {
        List<ProcessFlowHis> infoList = ProcessFlowHisMapper.INSTANCE.addDtoList2Entity(addProcessFlowHisDtoList);

        int size = infoList.size();
        int count = 0;
        for (ProcessFlowHis info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProcessFlowId(StringUtils.defaultString(info.getProcessFlowId()));
            info.setLogNo(StringUtils.defaultString(info.getLogNo()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setComponentId(StringUtils.defaultString(info.getComponentId()));
            info.setComponentCode(StringUtils.defaultString(info.getComponentCode()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setWorkshopId(StringUtils.defaultString(info.getWorkshopId()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setNextComponentProcessId(StringUtils.defaultString(info.getNextComponentProcessId()));
            info.setNextProcessId(StringUtils.defaultString(info.getNextProcessId()));
            info.setBeforeProcessIdStr(StringUtils.defaultString(info.getBeforeProcessIdStr()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式工序流-历史表信息
     *
     * @param modifyProcessFlowHisDto 更新款式工序流-历史表信息
     * @return 更新款式工序流-历史表信息
     */
    @Override
    public Boolean update(ProcessFlowHisModifyDto modifyProcessFlowHisDto) {
        ProcessFlowHis info = ProcessFlowHisMapper.INSTANCE.modifyDto2Entity(modifyProcessFlowHisDto);

        UpdateWrapper<ProcessFlowHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcessFlowHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式工序流-历史表信息
     *
     * @param id 款式工序流-历史表Id
     * @return 删除款式工序流-历史表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcessFlowHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessFlowHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式工序流-历史表 信息
     *
     * @param queryProcessFlowHisDto 查询款式工序流-历史表dto
     * @return 款式工序流-历史表 信息
     */
    @Override
    public ProcessFlowHis queryByModel(ProcessFlowHisQueryDto queryProcessFlowHisDto) {
        QueryWrapper<ProcessFlowHis> queryWrapper = buildQueryWrapper(queryProcessFlowHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式工序流-历史表ID查询款式工序流-历史表信息
     *
     * @param id 款式工序流-历史表ID
     * @return 根据款式工序流-历史表ID查询款式工序流-历史表信息
     */
    @Override
    public ProcessFlowHis queryById(String id) {
        QueryWrapper<ProcessFlowHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessFlowHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式工序流-历史表列表（不分页）
     *
     * @param queryProcessFlowHisDto 查询款式工序流-历史表dto
     * @return 款式工序流-历史表列表
     */
    @Override
    public List<ProcessFlowHis> queryList(ProcessFlowHisQueryDto queryProcessFlowHisDto) {

        // 1、查询款式工序流-历史表列表信息
        return dao.selectList(buildQueryWrapper(queryProcessFlowHisDto));
    }


    /**
     * 分页查询款式工序流-历史表列表
     *
     * @param queryProcessFlowHisDto 查询款式工序流-历史表dto
     * @return 款式工序流-历史表列表
     */
    @Override
    public PageInfo<ProcessFlowHisViewDto> queryProcessFlowHisPage(ProcessFlowHisQueryDto queryProcessFlowHisDto) {
        if (queryProcessFlowHisDto.getIndex() != null && queryProcessFlowHisDto.getSize() != null) {
            PageHelper.startPage(queryProcessFlowHisDto.getIndex(), queryProcessFlowHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式工序流-历史表列表信息
        List<ProcessFlowHis> infoList = dao.selectList(buildQueryWrapper(queryProcessFlowHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcessFlowHis> srcPageInfo = new PageInfo<>(infoList);

        return ProcessFlowHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式工序流-历史表条件信息
     *
     * @param queryProcessFlowHisDto 查询款式工序流-历史表dto
     * @return 查询款式工序流-历史表条件
     */
    private QueryWrapper<ProcessFlowHis> buildQueryWrapper(ProcessFlowHisQueryDto queryProcessFlowHisDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProcessFlowHisDto);
    }
}
