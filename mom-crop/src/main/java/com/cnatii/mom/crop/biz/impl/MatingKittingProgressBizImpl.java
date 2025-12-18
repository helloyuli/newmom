package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.crop.dto.add.MatingKittingProgressAddDto;
import com.cnatii.mom.common.crop.dto.modify.MatingKittingProgressModifyDto;
import com.cnatii.mom.common.crop.dto.query.MatingKittingProgressQueryDto;
import com.cnatii.mom.common.crop.dto.view.MatingKittingProgressViewDto;
import com.cnatii.mom.crop.biz.MatingKittingProgressBiz;
import com.cnatii.mom.crop.dao.MatingKittingProgressDao;
import com.cnatii.mom.crop.entity.MatingKittingProgress;
import com.cnatii.mom.crop.mapper.MatingKittingProgressMapper;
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
 * 配套齐套进度记录表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Service
public class MatingKittingProgressBizImpl extends ServiceImpl<MatingKittingProgressDao, MatingKittingProgress> implements MatingKittingProgressBiz {

    private final MatingKittingProgressDao dao;

    @Autowired(required = false)
    public MatingKittingProgressBizImpl(MatingKittingProgressDao dao) {
        this.dao = dao;
    }


    /**
     * 新增配套齐套进度记录表信息
     *
     * @param addMatingKittingProgressDto 新增配套齐套进度记录表信息
     * @return 新增配套齐套进度记录表信息
     */
    @Override
    public Boolean add(MatingKittingProgressAddDto addMatingKittingProgressDto) {
        MatingKittingProgress info = MatingKittingProgressMapper.INSTANCE.addDto2Entity(addMatingKittingProgressDto);
        if (addMatingKittingProgressDto.getIsAutoFillSpecial() != null && addMatingKittingProgressDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setCountryId(StringUtils.defaultString(info.getCountryId()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
        info.setProductInstructCropCode(StringUtils.defaultString(info.getProductInstructCropCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增配套齐套进度记录表信息
     *
     * @param addMatingKittingProgressDtoList 批量新增配套齐套进度记录表信息
     * @return 批量新增配套齐套进度记录表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MatingKittingProgressAddDto> addMatingKittingProgressDtoList) {
        List<MatingKittingProgress> infoList = MatingKittingProgressMapper.INSTANCE.addDtoList2Entity(addMatingKittingProgressDtoList);
        if (addMatingKittingProgressDtoList.get(0).getIsAutoFillSpecial() != null && addMatingKittingProgressDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MatingKittingProgress info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setCountryId(StringUtils.defaultString(info.getCountryId()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setProductInstructCropId(StringUtils.defaultString(info.getProductInstructCropId()));
            info.setProductInstructCropCode(StringUtils.defaultString(info.getProductInstructCropCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新配套齐套进度记录表信息
     *
     * @param modifyMatingKittingProgressDto 更新配套齐套进度记录表信息
     * @return 更新配套齐套进度记录表信息
     */
    @Override
    public Boolean update(MatingKittingProgressModifyDto modifyMatingKittingProgressDto) {
        MatingKittingProgress info = MatingKittingProgressMapper.INSTANCE.modifyDto2Entity(modifyMatingKittingProgressDto);
        if (modifyMatingKittingProgressDto.getIsAutoFillSpecial() != null && modifyMatingKittingProgressDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MatingKittingProgress> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MatingKittingProgress::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除配套齐套进度记录表信息
     *
     * @param id 配套齐套进度记录表Id
     * @return 删除配套齐套进度记录表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MatingKittingProgress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingKittingProgress::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询配套齐套进度记录表 信息
     *
     * @param queryMatingKittingProgressDto 查询配套齐套进度记录表dto
     * @return 配套齐套进度记录表 信息
     */
    @Override
    public MatingKittingProgress queryByModel(MatingKittingProgressQueryDto queryMatingKittingProgressDto) {
        QueryWrapper<MatingKittingProgress> queryWrapper = buildQueryWrapper(queryMatingKittingProgressDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据配套齐套进度记录表ID查询配套齐套进度记录表信息
     *
     * @param id 配套齐套进度记录表ID
     * @return 根据配套齐套进度记录表ID查询配套齐套进度记录表信息
     */
    @Override
    public MatingKittingProgress queryById(String id) {
        QueryWrapper<MatingKittingProgress> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MatingKittingProgress::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询配套齐套进度记录表列表（不分页）
     *
     * @param queryMatingKittingProgressDto 查询配套齐套进度记录表dto
     * @return 配套齐套进度记录表列表
     */
    @Override
    public List<MatingKittingProgress> queryList(MatingKittingProgressQueryDto queryMatingKittingProgressDto) {

        // 1、查询配套齐套进度记录表列表信息
        return dao.selectList(buildQueryWrapper(queryMatingKittingProgressDto));
    }


    /**
     * 分页查询配套齐套进度记录表列表
     *
     * @param queryMatingKittingProgressDto 查询配套齐套进度记录表dto
     * @return 配套齐套进度记录表列表
     */
    @Override
    public PageInfo<MatingKittingProgressViewDto> queryMatingKittingProgressPage(MatingKittingProgressQueryDto queryMatingKittingProgressDto) {
        if (queryMatingKittingProgressDto.getIndex() != null && queryMatingKittingProgressDto.getSize() != null) {
            PageHelper.startPage(queryMatingKittingProgressDto.getIndex(), queryMatingKittingProgressDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询配套齐套进度记录表列表信息
        List<MatingKittingProgress> infoList = dao.selectList(buildQueryWrapper(queryMatingKittingProgressDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MatingKittingProgress> srcPageInfo = new PageInfo<>(infoList);

        return MatingKittingProgressMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询配套齐套进度记录表条件信息
     *
     * @param queryMatingKittingProgressDto 查询配套齐套进度记录表dto
     * @return 查询配套齐套进度记录表条件
     */
    private QueryWrapper<MatingKittingProgress> buildQueryWrapper(MatingKittingProgressQueryDto queryMatingKittingProgressDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMatingKittingProgressDto);
    }

}