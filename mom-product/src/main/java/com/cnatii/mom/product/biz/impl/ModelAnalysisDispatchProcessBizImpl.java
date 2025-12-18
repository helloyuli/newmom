package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelAnalysisDispatchProcessAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelAnalysisDispatchProcessModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelAnalysisDispatchProcessQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelAnalysisDispatchProcessViewDto;
import com.cnatii.mom.product.biz.ModelAnalysisDispatchProcessBiz;
import com.cnatii.mom.product.dao.ModelAnalysisDispatchProcessDao;
import com.cnatii.mom.product.entity.ModelAnalysisDispatchProcess;
import com.cnatii.mom.product.mapper.ModelAnalysisDispatchProcessMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工序派工工序表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-07-16
 */
@Service
public class ModelAnalysisDispatchProcessBizImpl extends ServiceImpl<ModelAnalysisDispatchProcessDao, ModelAnalysisDispatchProcess> implements ModelAnalysisDispatchProcessBiz {

    private final ModelAnalysisDispatchProcessDao dao;

    @Autowired(required = false)
    public ModelAnalysisDispatchProcessBizImpl(ModelAnalysisDispatchProcessDao dao) {
        this.dao = dao;
    }


    /**
     * 新增工序派工工序表信息
     *
     * @param addModelAnalysisDispatchProcessDto 新增工序派工工序表信息
     * @return 新增工序派工工序表信息
     */
    @Override
    public Boolean add(ModelAnalysisDispatchProcessAddDto addModelAnalysisDispatchProcessDto) {
        ModelAnalysisDispatchProcess info = ModelAnalysisDispatchProcessMapper.INSTANCE.addDto2Entity(addModelAnalysisDispatchProcessDto);
        if (addModelAnalysisDispatchProcessDto.getIsAutoFillSpecial() != null && addModelAnalysisDispatchProcessDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
        info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
        info.setProcessId(StringUtils.defaultString(info.getProcessId()));
        info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
        info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增工序派工工序表信息
     *
     * @param addModelAnalysisDispatchProcessDtoList 批量新增工序派工工序表信息
     * @return 批量新增工序派工工序表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelAnalysisDispatchProcessAddDto> addModelAnalysisDispatchProcessDtoList) {
        List<ModelAnalysisDispatchProcess> infoList = ModelAnalysisDispatchProcessMapper.INSTANCE.addDtoList2Entity(addModelAnalysisDispatchProcessDtoList);
        if (addModelAnalysisDispatchProcessDtoList.get(0).getIsAutoFillSpecial() != null && addModelAnalysisDispatchProcessDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelAnalysisDispatchProcess info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setDispatchId(StringUtils.defaultString(info.getDispatchId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setWorkshopCode(StringUtils.defaultString(info.getWorkshopCode()));
            info.setWorkshopName(StringUtils.defaultString(info.getWorkshopName()));
            info.setProcessId(StringUtils.defaultString(info.getProcessId()));
            info.setProcessCode(StringUtils.defaultString(info.getProcessCode()));
            info.setProcessName(StringUtils.defaultString(info.getProcessName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新工序派工工序表信息
     *
     * @param modifyModelAnalysisDispatchProcessDto 更新工序派工工序表信息
     * @return 更新工序派工工序表信息
     */
    @Override
    public Boolean update(ModelAnalysisDispatchProcessModifyDto modifyModelAnalysisDispatchProcessDto) {
        ModelAnalysisDispatchProcess info = ModelAnalysisDispatchProcessMapper.INSTANCE.modifyDto2Entity(modifyModelAnalysisDispatchProcessDto);
        if (modifyModelAnalysisDispatchProcessDto.getIsAutoFillSpecial() != null && modifyModelAnalysisDispatchProcessDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelAnalysisDispatchProcess> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelAnalysisDispatchProcess::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除工序派工工序表信息
     *
     * @param id 工序派工工序表Id
     * @return 删除工序派工工序表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelAnalysisDispatchProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisDispatchProcess::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询工序派工工序表 信息
     *
     * @param queryModelAnalysisDispatchProcessDto 查询工序派工工序表dto
     * @return 工序派工工序表 信息
     */
    @Override
    public ModelAnalysisDispatchProcess queryByModel(ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto) {
        QueryWrapper<ModelAnalysisDispatchProcess> queryWrapper = buildQueryWrapper(queryModelAnalysisDispatchProcessDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据工序派工工序表ID查询工序派工工序表信息
     *
     * @param id 工序派工工序表ID
     * @return 根据工序派工工序表ID查询工序派工工序表信息
     */
    @Override
    public ModelAnalysisDispatchProcess queryById(String id) {
        QueryWrapper<ModelAnalysisDispatchProcess> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelAnalysisDispatchProcess::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询工序派工工序表列表（不分页）
     *
     * @param queryModelAnalysisDispatchProcessDto 查询工序派工工序表dto
     * @return 工序派工工序表列表
     */
    @Override
    public List<ModelAnalysisDispatchProcess> queryList(ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto) {

        // 1、查询工序派工工序表列表信息
        return dao.selectList(buildQueryWrapper(queryModelAnalysisDispatchProcessDto));
    }


    /**
     * 分页查询工序派工工序表列表
     *
     * @param queryModelAnalysisDispatchProcessDto 查询工序派工工序表dto
     * @return 工序派工工序表列表
     */
    @Override
    public PageInfo<ModelAnalysisDispatchProcessViewDto> queryModelAnalysisDispatchProcessPage(ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto) {
        if (queryModelAnalysisDispatchProcessDto.getIndex() != null && queryModelAnalysisDispatchProcessDto.getSize() != null) {
            PageHelper.startPage(queryModelAnalysisDispatchProcessDto.getIndex(), queryModelAnalysisDispatchProcessDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询工序派工工序表列表信息
        List<ModelAnalysisDispatchProcess> infoList = dao.selectList(buildQueryWrapper(queryModelAnalysisDispatchProcessDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelAnalysisDispatchProcess> srcPageInfo = new PageInfo<>(infoList);

        return ModelAnalysisDispatchProcessMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询工序派工工序表条件信息
     *
     * @param queryModelAnalysisDispatchProcessDto 查询工序派工工序表dto
     * @return 查询工序派工工序表条件
     */
    private QueryWrapper<ModelAnalysisDispatchProcess> buildQueryWrapper(ModelAnalysisDispatchProcessQueryDto queryModelAnalysisDispatchProcessDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelAnalysisDispatchProcessDto);
    }
}
