package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.ProcessConfigAddDto;
import com.cnatii.mom.common.data.dto.modify.ProcessConfigModifyDto;
import com.cnatii.mom.common.data.dto.query.ProcessConfigQueryDto;
import com.cnatii.mom.common.data.dto.view.ProcessConfigViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.data.biz.ProcessConfigBiz;
import com.cnatii.mom.data.dao.ProcessConfigDao;
import com.cnatii.mom.data.entity.ProcessConfig;
import com.cnatii.mom.data.mapper.ProcessConfigMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 流程配置表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ProcessConfigBizImpl extends ServiceImpl<ProcessConfigDao, ProcessConfig> implements ProcessConfigBiz {

    private final ProcessConfigDao dao;

    @Autowired(required = false)
    public ProcessConfigBizImpl(ProcessConfigDao dao) {
        this.dao = dao;
    }


    /**
     * 新增流程配置表信息
     *
     * @param addProcessConfigDto 新增流程配置表信息
     * @return 新增流程配置表信息
     */
    @Override
    public Boolean add(ProcessConfigAddDto addProcessConfigDto) {
        ProcessConfig info = ProcessConfigMapper.INSTANCE.addDto2Entity(addProcessConfigDto);
        if (addProcessConfigDto.getIsAutoFillSpecial() != null && addProcessConfigDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addProcessConfigDto.getIsAutoFill() != null && addProcessConfigDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setDefaultResponsibilityPersonId(StringUtils.defaultString(info.getDefaultResponsibilityPersonId()));
        info.setDefaultResponsibilityPersonName(StringUtils.defaultString(info.getDefaultResponsibilityPersonName()));
        info.setFrontProcessId(StringUtils.defaultString(info.getFrontProcessId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增流程配置表信息
     *
     * @param addProcessConfigDtoList 批量新增流程配置表信息
     * @return 批量新增流程配置表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProcessConfigAddDto> addProcessConfigDtoList) {
        List<ProcessConfig> infoList = ProcessConfigMapper.INSTANCE.addDtoList2Entity(addProcessConfigDtoList);
        if (addProcessConfigDtoList.get(0).getIsAutoFill() != null && addProcessConfigDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addProcessConfigDtoList.get(0).getIsAutoFillSpecial() != null && addProcessConfigDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ProcessConfig info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setDefaultResponsibilityPersonId(StringUtils.defaultString(info.getDefaultResponsibilityPersonId()));
            info.setDefaultResponsibilityPersonName(StringUtils.defaultString(info.getDefaultResponsibilityPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新流程配置表信息
     *
     * @param modifyProcessConfigDto 更新流程配置表信息
     * @return 更新流程配置表信息
     */
    @Override
    public Boolean update(ProcessConfigModifyDto modifyProcessConfigDto) {
        ProcessConfig info = ProcessConfigMapper.INSTANCE.modifyDto2Entity(modifyProcessConfigDto);
        if (modifyProcessConfigDto.getIsAutoFillSpecial() != null && modifyProcessConfigDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyProcessConfigDto.getIsAutoFill() != null && modifyProcessConfigDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProcessConfig> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcessConfig::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除流程配置表信息
     *
     * @param id 流程配置表Id
     * @return 删除流程配置表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcessConfig> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessConfig::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询流程配置表 信息
     *
     * @param queryProcessConfigDto 查询流程配置表dto
     * @return 流程配置表 信息
     */
    @Override
    public ProcessConfig queryByModel(ProcessConfigQueryDto queryProcessConfigDto) {
        QueryWrapper<ProcessConfig> queryWrapper = buildQueryWrapper(queryProcessConfigDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据流程配置表ID查询流程配置表信息
     *
     * @param id 流程配置表ID
     * @return 根据流程配置表ID查询流程配置表信息
     */
    @Override
    public ProcessConfig queryById(String id) {
        QueryWrapper<ProcessConfig> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessConfig::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询流程配置表列表（不分页）
     *
     * @param queryProcessConfigDto 查询流程配置表dto
     * @return 流程配置表列表
     */
    @Override
    public List<ProcessConfig> queryList(ProcessConfigQueryDto queryProcessConfigDto) {

        // 1、查询流程配置表列表信息
        return dao.selectList(buildQueryWrapper(queryProcessConfigDto));
    }


    /**
     * 分页查询流程配置表列表
     *
     * @param queryProcessConfigDto 查询流程配置表dto
     * @return 流程配置表列表
     */
    @Override
    public PageInfo<ProcessConfigViewDto> queryProcessConfigPage(ProcessConfigQueryDto queryProcessConfigDto) {
        if (queryProcessConfigDto.getIndex() != null && queryProcessConfigDto.getSize() != null) {
            PageHelper.startPage(queryProcessConfigDto.getIndex(), queryProcessConfigDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询流程配置表列表信息
        List<ProcessConfig> infoList = dao.selectList(buildQueryWrapper(queryProcessConfigDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcessConfig> srcPageInfo = new PageInfo<>(infoList);

        return ProcessConfigMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询流程配置表条件信息
     *
     * @param queryProcessConfigDto 查询流程配置表dto
     * @return 查询流程配置表条件
     */
    private QueryWrapper<ProcessConfig> buildQueryWrapper(ProcessConfigQueryDto queryProcessConfigDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryProcessConfigDto);
    }
}
