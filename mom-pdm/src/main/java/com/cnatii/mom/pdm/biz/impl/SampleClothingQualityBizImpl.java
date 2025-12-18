package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SampleClothingQualityAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SampleClothingQualityModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingQualityQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingQualityViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingQualityBiz;
import com.cnatii.mom.pdm.dao.SampleClothingQualityDao;
import com.cnatii.mom.pdm.entity.SampleClothingQuality;
import com.cnatii.mom.pdm.mapper.SampleClothingQualityMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 样衣品质分析 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-10-15
 */
@Service
public class SampleClothingQualityBizImpl extends ServiceImpl<SampleClothingQualityDao, SampleClothingQuality> implements SampleClothingQualityBiz {

    private final SampleClothingQualityDao dao;

    @Autowired(required = false)
    public SampleClothingQualityBizImpl(SampleClothingQualityDao dao) {
        this.dao = dao;
    }


    /**
     * 新增样衣品质分析信息
     *
     * @param addSampleClothingQualityDto 新增样衣品质分析信息
     * @return 新增样衣品质分析信息
     */
    @Override
    public Boolean add(SampleClothingQualityAddDto addSampleClothingQualityDto) {
        SampleClothingQuality info = SampleClothingQualityMapper.INSTANCE.addDto2Entity(addSampleClothingQualityDto);
        if (addSampleClothingQualityDto.getIsAutoFillSpecial() != null && addSampleClothingQualityDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSampleClothingQualityDto.getIsAutoFill() != null && addSampleClothingQualityDto.getIsAutoFill()) {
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
        info.setQualityFeedback(StringUtils.defaultString(info.getQualityFeedback()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增样衣品质分析信息
     *
     * @param addSampleClothingQualityDtoList 批量新增样衣品质分析信息
     * @return 批量新增样衣品质分析信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SampleClothingQualityAddDto> addSampleClothingQualityDtoList) {
        List<SampleClothingQuality> infoList = SampleClothingQualityMapper.INSTANCE.addDtoList2Entity(addSampleClothingQualityDtoList);
        if (addSampleClothingQualityDtoList.get(0).getIsAutoFill() != null && addSampleClothingQualityDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSampleClothingQualityDtoList.get(0).getIsAutoFillSpecial() != null && addSampleClothingQualityDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SampleClothingQuality info : infoList) {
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
            info.setQualityFeedback(StringUtils.defaultString(info.getQualityFeedback()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新样衣品质分析信息
     *
     * @param modifySampleClothingQualityDto 更新样衣品质分析信息
     * @return 更新样衣品质分析信息
     */
    @Override
    public Boolean update(SampleClothingQualityModifyDto modifySampleClothingQualityDto) {
        SampleClothingQuality info = SampleClothingQualityMapper.INSTANCE.modifyDto2Entity(modifySampleClothingQualityDto);
        if (modifySampleClothingQualityDto.getIsAutoFillSpecial() != null && modifySampleClothingQualityDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySampleClothingQualityDto.getIsAutoFill() != null && modifySampleClothingQualityDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SampleClothingQuality> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SampleClothingQuality::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除样衣品质分析信息
     *
     * @param id 样衣品质分析Id
     * @return 删除样衣品质分析信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SampleClothingQuality> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingQuality::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询样衣品质分析 信息
     *
     * @param querySampleClothingQualityDto 查询样衣品质分析dto
     * @return 样衣品质分析 信息
     */
    @Override
    public SampleClothingQuality queryByModel(SampleClothingQualityQueryDto querySampleClothingQualityDto) {
        QueryWrapper<SampleClothingQuality> queryWrapper = buildQueryWrapper(querySampleClothingQualityDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据样衣品质分析ID查询样衣品质分析信息
     *
     * @param id 样衣品质分析ID
     * @return 根据样衣品质分析ID查询样衣品质分析信息
     */
    @Override
    public SampleClothingQuality queryById(String id) {
        QueryWrapper<SampleClothingQuality> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SampleClothingQuality::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询样衣品质分析列表（不分页）
     *
     * @param querySampleClothingQualityDto 查询样衣品质分析dto
     * @return 样衣品质分析列表
     */
    @Override
    public List<SampleClothingQuality> queryList(SampleClothingQualityQueryDto querySampleClothingQualityDto) {

        // 1、查询样衣品质分析列表信息
        return dao.selectList(buildQueryWrapper(querySampleClothingQualityDto));
    }


    /**
     * 分页查询样衣品质分析列表
     *
     * @param querySampleClothingQualityDto 查询样衣品质分析dto
     * @return 样衣品质分析列表
     */
    @Override
    public PageInfo<SampleClothingQualityViewDto> querySampleClothingQualityPage(SampleClothingQualityQueryDto querySampleClothingQualityDto) {
        if (querySampleClothingQualityDto.getIndex() != null && querySampleClothingQualityDto.getSize() != null) {
            PageHelper.startPage(querySampleClothingQualityDto.getIndex(), querySampleClothingQualityDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询样衣品质分析列表信息
        List<SampleClothingQuality> infoList = dao.selectList(buildQueryWrapper(querySampleClothingQualityDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SampleClothingQuality> srcPageInfo = new PageInfo<>(infoList);

        return SampleClothingQualityMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询样衣品质分析条件信息
     *
     * @param querySampleClothingQualityDto 查询样衣品质分析dto
     * @return 查询样衣品质分析条件
     */
    private QueryWrapper<SampleClothingQuality> buildQueryWrapper(SampleClothingQualityQueryDto querySampleClothingQualityDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySampleClothingQualityDto);
    }
}
