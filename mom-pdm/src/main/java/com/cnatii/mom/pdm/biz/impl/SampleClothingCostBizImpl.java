package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingCostAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingCostModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingCostQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingCostViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingCostBiz;
import com.cnatii.mom.pdm.dao.SampleClothingCostDao;
import com.cnatii.mom.pdm.entity.SampleClothingCost;
import com.cnatii.mom.pdm.mapper.SampleClothingCostMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 样衣核算成本 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-16
 */
@Service
public class SampleClothingCostBizImpl extends ServiceImpl<SampleClothingCostDao, SampleClothingCost> implements SampleClothingCostBiz {

    private final SampleClothingCostDao dao;

    @Autowired(required = false)
    public SampleClothingCostBizImpl(SampleClothingCostDao dao) {
        this.dao = dao;
    }


    /**
     * 新增样衣核算成本信息
     *
     * @param addSampleClothingCostDto 新增样衣核算成本信息
     * @return 新增样衣核算成本信息
     */
    @Override
    public Boolean add(SampleClothingCostAddDto addSampleClothingCostDto) {
        SampleClothingCost info = SampleClothingCostMapper.INSTANCE.addDto2Entity(addSampleClothingCostDto);
        if (addSampleClothingCostDto.getIsAutoFillSpecial() != null && addSampleClothingCostDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSampleClothingCostDto.getIsAutoFill() != null && addSampleClothingCostDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
        info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
        info.setStageName(StringUtils.defaultString(info.getStageName()));
        info.setStageCode(StringUtils.defaultString(info.getStageCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣核算成本信息
     *
     * @param addSampleClothingCostDtoList 批量新增样衣核算成本信息
     * @return 批量新增样衣核算成本信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SampleClothingCostAddDto> addSampleClothingCostDtoList) {
        List<SampleClothingCost> infoList = SampleClothingCostMapper.INSTANCE.addDtoList2Entity(addSampleClothingCostDtoList);
        if (addSampleClothingCostDtoList.get(0).getIsAutoFill() != null && addSampleClothingCostDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSampleClothingCostDtoList.get(0).getIsAutoFillSpecial() != null && addSampleClothingCostDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SampleClothingCost info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
            info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
            info.setStageName(StringUtils.defaultString(info.getStageName()));
            info.setStageCode(StringUtils.defaultString(info.getStageCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setColourDetails(StringUtils.defaultString(info.getColourDetails()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新样衣核算成本信息
     *
     * @param modifySampleClothingCostDto 更新样衣核算成本信息
     * @return 更新样衣核算成本信息
     */
    @Override
    public Boolean update(SampleClothingCostModifyDto modifySampleClothingCostDto) {
        SampleClothingCost info = SampleClothingCostMapper.INSTANCE.modifyDto2Entity(modifySampleClothingCostDto);
        if (modifySampleClothingCostDto.getIsAutoFillSpecial() != null && modifySampleClothingCostDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySampleClothingCostDto.getIsAutoFill() != null && modifySampleClothingCostDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SampleClothingCost> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SampleClothingCost::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除样衣核算成本信息
     *
     * @param id 样衣核算成本Id
     * @return 删除样衣核算成本信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SampleClothingCost> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingCost::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣核算成本 信息
     *
     * @param querySampleClothingCostDto 查询样衣核算成本dto
     * @return 样衣核算成本 信息
     */
    @Override
    public SampleClothingCost queryByModel(SampleClothingCostQueryDto querySampleClothingCostDto) {
        QueryWrapper<SampleClothingCost> queryWrapper = buildQueryWrapper(querySampleClothingCostDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据样衣核算成本ID查询样衣核算成本信息
     *
     * @param id 样衣核算成本ID
     * @return 根据样衣核算成本ID查询样衣核算成本信息
     */
    @Override
    public SampleClothingCost queryById(String id) {
        QueryWrapper<SampleClothingCost> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingCost::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣核算成本列表（不分页）
     *
     * @param querySampleClothingCostDto 查询样衣核算成本dto
     * @return 样衣核算成本列表
     */
    @Override
    public List<SampleClothingCost> queryList(SampleClothingCostQueryDto querySampleClothingCostDto) {

        // 1、查询样衣核算成本列表信息
        return dao.selectList(buildQueryWrapper(querySampleClothingCostDto));
    }


    /**
     * 分页查询样衣核算成本列表
     *
     * @param querySampleClothingCostDto 查询样衣核算成本dto
     * @return 样衣核算成本列表
     */
    @Override
    public PageInfo<SampleClothingCostViewDto> querySampleClothingCostPage(SampleClothingCostQueryDto querySampleClothingCostDto) {
        if (querySampleClothingCostDto.getIndex() != null && querySampleClothingCostDto.getSize() != null) {
            PageHelper.startPage(querySampleClothingCostDto.getIndex(), querySampleClothingCostDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询样衣核算成本列表信息
        List<SampleClothingCost> infoList = dao.selectList(buildQueryWrapper(querySampleClothingCostDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SampleClothingCost> srcPageInfo = new PageInfo<>(infoList);

        return SampleClothingCostMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询样衣核算成本条件信息
     *
     * @param querySampleClothingCostDto 查询样衣核算成本dto
     * @return 查询样衣核算成本条件
     */
    private QueryWrapper<SampleClothingCost> buildQueryWrapper(SampleClothingCostQueryDto querySampleClothingCostDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySampleClothingCostDto);
    }
}
