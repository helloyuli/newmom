package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.LineUsageProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.LineUsageProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.LineUsageProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.LineUsageProcessViewDto;
import com.cnatii.mom.product.biz.LineUsageProcessBiz;
import com.cnatii.mom.product.dao.LineUsageProcessDao;
import com.cnatii.mom.product.entity.LineUsageProcess;
import com.cnatii.mom.product.mapper.LineUsageProcessMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 线用量工序表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-06
 */
@Service
public class LineUsageProcessBizImpl extends ServiceImpl<LineUsageProcessDao, LineUsageProcess> implements LineUsageProcessBiz {

    private final LineUsageProcessDao dao;

    @Autowired(required = false)
    public LineUsageProcessBizImpl(LineUsageProcessDao dao) {
        this.dao = dao;
    }


    /**
     * 新增线用量工序表信息
     *
     * @param addLineUsageProcessDto 新增线用量工序表信息
     * @return 新增线用量工序表信息
     */
    @Override
    public Boolean add(LineUsageProcessAddDto addLineUsageProcessDto) {
        LineUsageProcess info = LineUsageProcessMapper.INSTANCE.addDto2Entity(addLineUsageProcessDto);
        if (addLineUsageProcessDto.getIsAutoFillSpecial() != null && addLineUsageProcessDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setLineUsageId(StringUtils.defaultString(info.getLineUsageId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));
        info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));
        info.setDeviceTypeName(StringUtils.defaultString(info.getDeviceTypeName()));
        info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setComponent(StringUtils.defaultString(info.getComponent()));
        info.setComponentName(StringUtils.defaultString(info.getComponentName()));
        info.setStitchType(StringUtils.defaultString(info.getStitchType()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增线用量工序表信息
     *
     * @param addLineUsageProcessDtoList 批量新增线用量工序表信息
     * @return 批量新增线用量工序表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<LineUsageProcessAddDto> addLineUsageProcessDtoList) {
        List<LineUsageProcess> infoList = LineUsageProcessMapper.INSTANCE.addDtoList2Entity(addLineUsageProcessDtoList);
        if (addLineUsageProcessDtoList.get(0).getIsAutoFillSpecial() != null && addLineUsageProcessDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (LineUsageProcess info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setLineUsageId(StringUtils.defaultString(info.getLineUsageId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));
            info.setDeviceTypeId(StringUtils.defaultString(info.getDeviceTypeId()));
            info.setDeviceTypeName(StringUtils.defaultString(info.getDeviceTypeName()));
            info.setWorkshop(StringUtils.defaultString(info.getWorkshop()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setComponent(StringUtils.defaultString(info.getComponent()));
            info.setComponentName(StringUtils.defaultString(info.getComponentName()));
            info.setStitchType(StringUtils.defaultString(info.getStitchType()));
        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新线用量工序表信息
     *
     * @param modifyLineUsageProcessDto 更新线用量工序表信息
     * @return 更新线用量工序表信息
     */
    @Override
    public Boolean update(LineUsageProcessModifyDto modifyLineUsageProcessDto) {
        LineUsageProcess info = LineUsageProcessMapper.INSTANCE.modifyDto2Entity(modifyLineUsageProcessDto);
        if (modifyLineUsageProcessDto.getIsAutoFillSpecial() != null && modifyLineUsageProcessDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<LineUsageProcess> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(LineUsageProcess::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除线用量工序表信息
     *
     * @param id 线用量工序表Id
     * @return 删除线用量工序表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<LineUsageProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineUsageProcess::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询线用量工序表 信息
     *
     * @param queryLineUsageProcessDto 查询线用量工序表dto
     * @return 线用量工序表 信息
     */
    @Override
    public LineUsageProcess queryByModel(LineUsageProcessQueryDto queryLineUsageProcessDto) {
        QueryWrapper<LineUsageProcess> queryWrapper = buildQueryWrapper(queryLineUsageProcessDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据线用量工序表ID查询线用量工序表信息
     *
     * @param id 线用量工序表ID
     * @return 根据线用量工序表ID查询线用量工序表信息
     */
    @Override
    public LineUsageProcess queryById(String id) {
        QueryWrapper<LineUsageProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(LineUsageProcess::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询线用量工序表列表（不分页）
     *
     * @param queryLineUsageProcessDto 查询线用量工序表dto
     * @return 线用量工序表列表
     */
    @Override
    public List<LineUsageProcess> queryList(LineUsageProcessQueryDto queryLineUsageProcessDto) {

        // 1、查询线用量工序表列表信息
        return dao.selectList(buildQueryWrapper(queryLineUsageProcessDto));
    }


    /**
     * 分页查询线用量工序表列表
     *
     * @param queryLineUsageProcessDto 查询线用量工序表dto
     * @return 线用量工序表列表
     */
    @Override
    public PageInfo<LineUsageProcessViewDto> queryLineUsageProcessPage(LineUsageProcessQueryDto queryLineUsageProcessDto) {
        if (queryLineUsageProcessDto.getIndex() != null && queryLineUsageProcessDto.getSize() != null) {
            PageHelper.startPage(queryLineUsageProcessDto.getIndex(), queryLineUsageProcessDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询线用量工序表列表信息
        List<LineUsageProcess> infoList = dao.selectList(buildQueryWrapper(queryLineUsageProcessDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<LineUsageProcess> srcPageInfo = new PageInfo<>(infoList);

        return LineUsageProcessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询线用量工序表条件信息
     *
     * @param queryLineUsageProcessDto 查询线用量工序表dto
     * @return 查询线用量工序表条件
     */
    private QueryWrapper<LineUsageProcess> buildQueryWrapper(LineUsageProcessQueryDto queryLineUsageProcessDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryLineUsageProcessDto);
    }
}
