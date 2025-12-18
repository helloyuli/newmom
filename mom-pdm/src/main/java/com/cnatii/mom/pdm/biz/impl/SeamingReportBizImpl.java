package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SeamingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SeamingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SeamingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SeamingReportViewDto;
import com.cnatii.mom.pdm.biz.SeamingReportBiz;
import com.cnatii.mom.pdm.dao.SeamingReportDao;
import com.cnatii.mom.pdm.entity.SeamingReport;
import com.cnatii.mom.pdm.mapper.SeamingReportMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 缝制报工表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class SeamingReportBizImpl extends ServiceImpl<SeamingReportDao, SeamingReport> implements SeamingReportBiz {

    private final SeamingReportDao dao;

    @Autowired(required = false)
    public SeamingReportBizImpl(SeamingReportDao dao) {
        this.dao = dao;
    }


    /**
     * 新增缝制报工表信息
     *
     * @param addSeamingReportDto 新增缝制报工表信息
     * @return 新增缝制报工表信息
     */
    @Override
    public Boolean add(SeamingReportAddDto addSeamingReportDto) {
        SeamingReport info = SeamingReportMapper.INSTANCE.addDto2Entity(addSeamingReportDto);
        if (addSeamingReportDto.getIsAutoFillSpecial() != null && addSeamingReportDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSeamingReportDto.getIsAutoFill() != null && addSeamingReportDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setPickMaterialId(StringUtils.defaultString(info.getPickMaterialId()));
        info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
        info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增缝制报工表信息
     *
     * @param addSeamingReportDtoList 批量新增缝制报工表信息
     * @return 批量新增缝制报工表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SeamingReportAddDto> addSeamingReportDtoList) {
        List<SeamingReport> infoList = SeamingReportMapper.INSTANCE.addDtoList2Entity(addSeamingReportDtoList);
        if (addSeamingReportDtoList.get(0).getIsAutoFill() != null && addSeamingReportDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSeamingReportDtoList.get(0).getIsAutoFillSpecial() != null && addSeamingReportDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SeamingReport info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setPickMaterialId(StringUtils.defaultString(info.getPickMaterialId()));
            info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
            info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新缝制报工表信息
     *
     * @param modifySeamingReportDto 更新缝制报工表信息
     * @return 更新缝制报工表信息
     */
    @Override
    public Boolean update(SeamingReportModifyDto modifySeamingReportDto) {
        SeamingReport info = SeamingReportMapper.INSTANCE.modifyDto2Entity(modifySeamingReportDto);
        if (modifySeamingReportDto.getIsAutoFillSpecial() != null && modifySeamingReportDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySeamingReportDto.getIsAutoFill() != null && modifySeamingReportDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SeamingReport> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SeamingReport::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除缝制报工表信息
     *
     * @param id 缝制报工表Id
     * @return 删除缝制报工表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SeamingReport> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SeamingReport::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询缝制报工表 信息
     *
     * @param querySeamingReportDto 查询缝制报工表dto
     * @return 缝制报工表 信息
     */
    @Override
    public SeamingReport queryByModel(SeamingReportQueryDto querySeamingReportDto) {
        QueryWrapper<SeamingReport> queryWrapper = buildQueryWrapper(querySeamingReportDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据缝制报工表ID查询缝制报工表信息
     *
     * @param id 缝制报工表ID
     * @return 根据缝制报工表ID查询缝制报工表信息
     */
    @Override
    public SeamingReport queryById(String id) {
        QueryWrapper<SeamingReport> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SeamingReport::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询缝制报工表列表（不分页）
     *
     * @param querySeamingReportDto 查询缝制报工表dto
     * @return 缝制报工表列表
     */
    @Override
    public List<SeamingReport> queryList(SeamingReportQueryDto querySeamingReportDto) {

        // 1、查询缝制报工表列表信息
        return dao.selectList(buildQueryWrapper(querySeamingReportDto));
    }


    /**
     * 分页查询缝制报工表列表
     *
     * @param querySeamingReportDto 查询缝制报工表dto
     * @return 缝制报工表列表
     */
    @Override
    public PageInfo<SeamingReportViewDto> querySeamingReportPage(SeamingReportQueryDto querySeamingReportDto) {
        if (querySeamingReportDto.getIndex() != null && querySeamingReportDto.getSize() != null) {
            PageHelper.startPage(querySeamingReportDto.getIndex(), querySeamingReportDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询缝制报工表列表信息
        List<SeamingReport> infoList = dao.selectList(buildQueryWrapper(querySeamingReportDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SeamingReport> srcPageInfo = new PageInfo<>(infoList);

        return SeamingReportMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询缝制报工表条件信息
     *
     * @param querySeamingReportDto 查询缝制报工表dto
     * @return 查询缝制报工表条件
     */
    private QueryWrapper<SeamingReport> buildQueryWrapper(SeamingReportQueryDto querySeamingReportDto) {

        QueryWrapper<SeamingReport> queryWrapper = QueryWrapperUtil.buildQueryWrapper(querySeamingReportDto);
        if (CollUtil.isNotEmpty(querySeamingReportDto.getSelectColumns())) {
            queryWrapper.select(querySeamingReportDto.getSelectColumns());
        }
        if (CollUtil.isNotEmpty(querySeamingReportDto.getGroupByColumns())) {
            queryWrapper.groupBy(querySeamingReportDto.getGroupByColumns());
        }
        return queryWrapper;
    }
}
