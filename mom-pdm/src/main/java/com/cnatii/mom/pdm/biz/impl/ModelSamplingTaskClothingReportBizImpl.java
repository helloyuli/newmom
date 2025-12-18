package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSamplingTaskClothingReportAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSamplingTaskClothingReportModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSamplingTaskClothingReportQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSamplingTaskClothingReportViewDto;
import com.cnatii.mom.pdm.biz.ModelSamplingTaskClothingReportBiz;
import com.cnatii.mom.pdm.dao.ModelSamplingTaskClothingReportDao;
import com.cnatii.mom.pdm.entity.ModelSamplingTaskClothingReport;
import com.cnatii.mom.pdm.mapper.ModelSamplingTaskClothingReportMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 打样管理样衣质检报工表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Service
public class ModelSamplingTaskClothingReportBizImpl extends ServiceImpl<ModelSamplingTaskClothingReportDao, ModelSamplingTaskClothingReport> implements ModelSamplingTaskClothingReportBiz {

    private final ModelSamplingTaskClothingReportDao dao;

    @Autowired(required = false)
    public ModelSamplingTaskClothingReportBizImpl(ModelSamplingTaskClothingReportDao dao) {
        this.dao = dao;
    }


    /**
     * 新增打样管理样衣质检报工表信息
     *
     * @param addModelSamplingTaskClothingReportDto 新增打样管理样衣质检报工表信息
     * @return 新增打样管理样衣质检报工表信息
     */
    @Override
    public Boolean add(ModelSamplingTaskClothingReportAddDto addModelSamplingTaskClothingReportDto) {
        ModelSamplingTaskClothingReport info = ModelSamplingTaskClothingReportMapper.INSTANCE.addDto2Entity(addModelSamplingTaskClothingReportDto);
        if (addModelSamplingTaskClothingReportDto.getIsAutoFillSpecial() != null && addModelSamplingTaskClothingReportDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSamplingTaskClothingReportDto.getIsAutoFill() != null && addModelSamplingTaskClothingReportDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
        info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增打样管理样衣质检报工表信息
     *
     * @param addModelSamplingTaskClothingReportDtoList 批量新增打样管理样衣质检报工表信息
     * @return 批量新增打样管理样衣质检报工表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSamplingTaskClothingReportAddDto> addModelSamplingTaskClothingReportDtoList) {
        List<ModelSamplingTaskClothingReport> infoList = ModelSamplingTaskClothingReportMapper.INSTANCE.addDtoList2Entity(addModelSamplingTaskClothingReportDtoList);
        if (addModelSamplingTaskClothingReportDtoList.get(0).getIsAutoFill() != null && addModelSamplingTaskClothingReportDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSamplingTaskClothingReportDtoList.get(0).getIsAutoFillSpecial() != null && addModelSamplingTaskClothingReportDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSamplingTaskClothingReport info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setReportPersonId(StringUtils.defaultString(info.getReportPersonId()));
            info.setReportPersonName(StringUtils.defaultString(info.getReportPersonName()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新打样管理样衣质检报工表信息
     *
     * @param modifyModelSamplingTaskClothingReportDto 更新打样管理样衣质检报工表信息
     * @return 更新打样管理样衣质检报工表信息
     */
    @Override
    public Boolean update(ModelSamplingTaskClothingReportModifyDto modifyModelSamplingTaskClothingReportDto) {
        ModelSamplingTaskClothingReport info = ModelSamplingTaskClothingReportMapper.INSTANCE.modifyDto2Entity(modifyModelSamplingTaskClothingReportDto);
        if (modifyModelSamplingTaskClothingReportDto.getIsAutoFillSpecial() != null && modifyModelSamplingTaskClothingReportDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSamplingTaskClothingReportDto.getIsAutoFill() != null && modifyModelSamplingTaskClothingReportDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSamplingTaskClothingReport> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSamplingTaskClothingReport::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除打样管理样衣质检报工表信息
     *
     * @param id 打样管理样衣质检报工表Id
     * @return 删除打样管理样衣质检报工表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSamplingTaskClothingReport> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskClothingReport::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询打样管理样衣质检报工表 信息
     *
     * @param queryModelSamplingTaskClothingReportDto 查询打样管理样衣质检报工表dto
     * @return 打样管理样衣质检报工表 信息
     */
    @Override
    public ModelSamplingTaskClothingReport queryByModel(ModelSamplingTaskClothingReportQueryDto queryModelSamplingTaskClothingReportDto) {
        QueryWrapper<ModelSamplingTaskClothingReport> queryWrapper = buildQueryWrapper(queryModelSamplingTaskClothingReportDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据打样管理样衣质检报工表ID查询打样管理样衣质检报工表信息
     *
     * @param id 打样管理样衣质检报工表ID
     * @return 根据打样管理样衣质检报工表ID查询打样管理样衣质检报工表信息
     */
    @Override
    public ModelSamplingTaskClothingReport queryById(String id) {
        QueryWrapper<ModelSamplingTaskClothingReport> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSamplingTaskClothingReport::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询打样管理样衣质检报工表列表（不分页）
     *
     * @param queryModelSamplingTaskClothingReportDto 查询打样管理样衣质检报工表dto
     * @return 打样管理样衣质检报工表列表
     */
    @Override
    public List<ModelSamplingTaskClothingReport> queryList(ModelSamplingTaskClothingReportQueryDto queryModelSamplingTaskClothingReportDto) {

        // 1、查询打样管理样衣质检报工表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSamplingTaskClothingReportDto));
    }


    /**
     * 分页查询打样管理样衣质检报工表列表
     *
     * @param queryModelSamplingTaskClothingReportDto 查询打样管理样衣质检报工表dto
     * @return 打样管理样衣质检报工表列表
     */
    @Override
    public PageInfo<ModelSamplingTaskClothingReportViewDto> queryModelSamplingTaskClothingReportPage(ModelSamplingTaskClothingReportQueryDto queryModelSamplingTaskClothingReportDto) {
        if (queryModelSamplingTaskClothingReportDto.getIndex() != null && queryModelSamplingTaskClothingReportDto.getSize() != null) {
            PageHelper.startPage(queryModelSamplingTaskClothingReportDto.getIndex(), queryModelSamplingTaskClothingReportDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询打样管理样衣质检报工表列表信息
        List<ModelSamplingTaskClothingReport> infoList = dao.selectList(buildQueryWrapper(queryModelSamplingTaskClothingReportDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSamplingTaskClothingReport> srcPageInfo = new PageInfo<>(infoList);

        return ModelSamplingTaskClothingReportMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询打样管理样衣质检报工表条件信息
     *
     * @param queryModelSamplingTaskClothingReportDto 查询打样管理样衣质检报工表dto
     * @return 查询打样管理样衣质检报工表条件
     */
    private QueryWrapper<ModelSamplingTaskClothingReport> buildQueryWrapper(ModelSamplingTaskClothingReportQueryDto queryModelSamplingTaskClothingReportDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelSamplingTaskClothingReportDto);
    }
}
