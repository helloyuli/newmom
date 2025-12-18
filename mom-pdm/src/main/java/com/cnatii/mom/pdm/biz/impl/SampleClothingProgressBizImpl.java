package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.pdm.dto.query.SampleClothingProgressQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SampleClothingProgressViewDto;
import com.cnatii.mom.pdm.biz.SampleClothingProgressBiz;
import com.cnatii.mom.pdm.dao.SampleClothingProgressDao;
import com.cnatii.mom.pdm.entity.SampleClothingProgress;
import com.cnatii.mom.pdm.mapper.SampleClothingProgressMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 样衣进度
 */
@Service
public class SampleClothingProgressBizImpl extends ServiceImpl<SampleClothingProgressDao, SampleClothingProgress> implements SampleClothingProgressBiz {

    private final SampleClothingProgressDao dao;

    @Autowired(required = false)
    public SampleClothingProgressBizImpl(SampleClothingProgressDao dao) {
        this.dao = dao;
    }


    @Override
    public PageInfo<SampleClothingProgressViewDto> queryPageList(SampleClothingProgressQueryDto queryVo) {
        if (queryVo.getIndex() != null && queryVo.getSize() != null) {
            PageHelper.startPage(queryVo.getIndex(), queryVo.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        List<SampleClothingProgress> infoList = dao.selectList(QueryWrapperUtil.buildQueryWrapper(queryVo));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SampleClothingProgress> srcPageInfo = new PageInfo<>(infoList);

        return SampleClothingProgressMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public SampleClothingProgress queryByModel(SampleClothingProgress progress) {
        if (progress == null) {
            return null;
        }

        LambdaQueryWrapper<SampleClothingProgress> queryWrapper = new LambdaQueryWrapper<>();
        
        // 根据款号、款ID、品牌、季度、阶段联合查询唯一记录
        if (StrUtil.isNotBlank(progress.getModelCode())) {
            queryWrapper.eq(SampleClothingProgress::getModelCode, progress.getModelCode());
        }
        if (StrUtil.isNotBlank(progress.getModelId())) {
            queryWrapper.eq(SampleClothingProgress::getModelId, progress.getModelId());
        }
        if (StrUtil.isNotBlank(progress.getBrandId())) {
            queryWrapper.eq(SampleClothingProgress::getBrandId, progress.getBrandId());
        }
        if (StrUtil.isNotBlank(progress.getQuarterDictionaryDetailCode())) {
            queryWrapper.eq(SampleClothingProgress::getQuarterDictionaryDetailCode, progress.getQuarterDictionaryDetailCode());
        }
        if (StrUtil.isNotBlank(progress.getStageDictionaryDetailCode())) {
            queryWrapper.eq(SampleClothingProgress::getStageDictionaryDetailCode, progress.getStageDictionaryDetailCode());
        }

        return dao.selectOne(queryWrapper);
    }
}
