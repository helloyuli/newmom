package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataProcessLibAddDto;
import com.cnatii.mom.common.data.dto.modify.DataProcessLibModifyDto;
import com.cnatii.mom.common.data.dto.query.DataProcessLibQueryDto;
import com.cnatii.mom.common.data.dto.view.DataProcessLibViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.ProcessLibBiz;
import com.cnatii.mom.data.dao.ProcessLibDao;
import com.cnatii.mom.data.entity.ProcessLib;
import com.cnatii.mom.data.mapper.ProcessLibMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 工序库 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Service
public class ProcessLibBizImpl extends ServiceImpl<ProcessLibDao, ProcessLib> implements ProcessLibBiz {

    private final ProcessLibDao dao;

    @Autowired(required = false)
    public ProcessLibBizImpl(ProcessLibDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工序库信息
     *
     * @param addProcessLibDto 新增工序库信息
     * @return 新增工序库信息
     */
    @Override
    public String add(DataProcessLibAddDto addProcessLibDto) {
        ProcessLib info = ProcessLibMapper.INSTANCE.addDto2Entity(addProcessLibDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setMachineType(StringUtils.defaultString(info.getMachineType()));
        info.setMachineName(StringUtils.defaultString(info.getMachineName()));
        info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setKnittingCode(StringUtils.defaultString(info.getKnittingCode()));
        info.setKnittingName(StringUtils.defaultString(info.getKnittingName()));
        info.setClothingTypeCode(StringUtils.defaultString(info.getClothingTypeCode()));
        info.setClothingTypeName(StringUtils.defaultString(info.getClothingTypeName()));
        info.setStyleType(StringUtils.defaultString(info.getStyleType()));
        info.setStyleName(StringUtils.defaultString(info.getStyleName()));
        info.setComponent(StringUtils.defaultString(info.getComponent()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));
        info.setProcessLevel(StringUtils.defaultString(info.getProcessLevel()));
        info.setCategoryCode(StringUtils.defaultString(info.getCategoryCode()));

        if (dao.insert(info) > 0) {
            return info.getId();
        } else {
            return null;
        }
    }


    /**
     * 批量新增工序库信息
     *
     * @param addProcessLibDtoList 批量新增工序库信息
     * @return 批量新增工序库信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<ProcessLib> batchAdd(List<DataProcessLibAddDto> addProcessLibDtoList) {
        List<ProcessLib> infoList = ProcessLibMapper.INSTANCE.addDtoList2Entity(addProcessLibDtoList);

        int size = infoList.size();
        int count = 0;
        for (ProcessLib info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setMachineType(StringUtils.defaultString(info.getMachineType()));
            info.setMachineName(StringUtils.defaultString(info.getMachineName()));
            info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setKnittingCode(StringUtils.defaultString(info.getKnittingCode()));
            info.setKnittingName(StringUtils.defaultString(info.getKnittingName()));
            info.setClothingTypeCode(StringUtils.defaultString(info.getClothingTypeCode()));
            info.setClothingTypeName(StringUtils.defaultString(info.getClothingTypeName()));
            info.setStyleType(StringUtils.defaultString(info.getStyleType()));
            info.setStyleName(StringUtils.defaultString(info.getStyleName()));
            info.setComponent(StringUtils.defaultString(info.getComponent()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setProcessLevel(StringUtils.defaultString(info.getProcessLevel()));


            count += dao.insert(info);
        }
        if (size == count) {
            return infoList;
        }
        return null;
    }


    /**
     * 更新工序库信息
     *
     * @param modifyProcessLibDto 更新工序库信息
     * @return 更新工序库信息
     */
    @Override
    public Boolean update(DataProcessLibModifyDto modifyProcessLibDto) {
        ProcessLib info = ProcessLibMapper.INSTANCE.modifyDto2Entity(modifyProcessLibDto);

        UpdateWrapper<ProcessLib> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProcessLib::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工序库信息
     *
     * @param id 工序库Id
     * @return 删除工序库信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProcessLib> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessLib::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工序库 信息
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return 工序库 信息
     */
    @Override
    public ProcessLib queryByModel(DataProcessLibQueryDto queryProcessLibDto) {
        QueryWrapper<ProcessLib> queryWrapper = buildQueryWrapper(queryProcessLibDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工序库ID查询工序库信息
     *
     * @param id 工序库ID
     * @return 根据工序库ID查询工序库信息
     */
    @Override
    public ProcessLib queryById(String id) {
        QueryWrapper<ProcessLib> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProcessLib::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工序库列表（不分页）
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return 工序库列表
     */
    @Override
    public List<ProcessLib> queryList(DataProcessLibQueryDto queryProcessLibDto) {

        // 1、查询工序库列表信息
        return dao.selectList(buildQueryWrapper(queryProcessLibDto));
    }

    @Override
    public List<String> queryIdList(DataProcessLibQueryDto queryProcessLibDto) {
        QueryWrapper<ProcessLib> processLibQueryWrapper = buildQueryWrapper(queryProcessLibDto);
        processLibQueryWrapper.select("id");
        List<ProcessLib> processLibList = dao.selectList(processLibQueryWrapper);
        if (CollUtil.isNotEmpty(processLibList)) {
            return processLibList.stream().map(ProcessLib::getId).toList();
        }
        return List.of();
    }


    /**
     * 分页查询工序库列表
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return 工序库列表
     */
    @Override
    public PageInfo<DataProcessLibViewDto> queryProcessLibPage(DataProcessLibQueryDto queryProcessLibDto) {
        if (queryProcessLibDto.getIndex() != null && queryProcessLibDto.getSize() != null) {
            PageHelper.startPage(queryProcessLibDto.getIndex(), queryProcessLibDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工序库列表信息
        List<ProcessLib> infoList = dao.selectList(buildQueryWrapper(queryProcessLibDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProcessLib> srcPageInfo = new PageInfo<>(infoList);

        return ProcessLibMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工序库条件信息
     *
     * @param queryProcessLibDto 查询工序库dto
     * @return 查询工序库条件
     */
    private QueryWrapper<ProcessLib> buildQueryWrapper(DataProcessLibQueryDto queryProcessLibDto) {
        QueryWrapper<ProcessLib> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryProcessLibDto);

        if (CollUtil.isNotEmpty(queryProcessLibDto.getNoSpaceProcessNameList())) {
            queryWrapper.in("TRIM(process_name)", queryProcessLibDto.getNoSpaceProcessNameList());
        }
        return queryWrapper;
    }
}
