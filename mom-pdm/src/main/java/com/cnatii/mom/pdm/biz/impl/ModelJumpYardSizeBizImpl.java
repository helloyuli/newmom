package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.pdm.biz.ModelJumpYardSizeBiz;
import com.cnatii.mom.pdm.dao.ModelJumpYardSizeDao;
import com.cnatii.mom.pdm.dto.add.ModelJumpYardSizeAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardSizeModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardSizeViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYardSize;
import com.cnatii.mom.pdm.mapper.ModelJumpYardSizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 跳码配置基础码表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Service
public class ModelJumpYardSizeBizImpl extends ServiceImpl<ModelJumpYardSizeDao, ModelJumpYardSize> implements ModelJumpYardSizeBiz {

    private final ModelJumpYardSizeDao dao;

    @Autowired(required = false)
    public ModelJumpYardSizeBizImpl(ModelJumpYardSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增跳码配置基础码表信息
     *
     * @param addModelJumpYardSizeDto 新增跳码配置基础码表信息
     * @return 新增跳码配置基础码表信息
     */
    @Override
    public Boolean add(ModelJumpYardSizeAddDto addModelJumpYardSizeDto) {
        ModelJumpYardSize info = ModelJumpYardSizeMapper.INSTANCE.addDto2Entity(addModelJumpYardSizeDto);
        if (addModelJumpYardSizeDto.getIsAutoFillSpecial() != null && addModelJumpYardSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setJumpYardId(StringUtils.defaultString(info.getJumpYardId()));
        info.setMeasurementMethhod(StringUtils.defaultString(info.getMeasurementMethhod()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setPartCodeMemo(StringUtils.defaultString(info.getPartCodeMemo()));
        info.setUdClothingDictionaryDetailCode(StringUtils.defaultString(info.getUdClothingDictionaryDetailCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增跳码配置基础码表信息
     *
     * @param addModelJumpYardSizeDtoList 批量新增跳码配置基础码表信息
     * @return 批量新增跳码配置基础码表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelJumpYardSizeAddDto> addModelJumpYardSizeDtoList) {
        List<ModelJumpYardSize> infoList = ModelJumpYardSizeMapper.INSTANCE.addDtoList2Entity(addModelJumpYardSizeDtoList);
        if (addModelJumpYardSizeDtoList.get(0).getIsAutoFillSpecial() != null && addModelJumpYardSizeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelJumpYardSize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setJumpYardId(StringUtils.defaultString(info.getJumpYardId()));
            info.setMeasurementMethhod(StringUtils.defaultString(info.getMeasurementMethhod()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setPartCodeMemo(StringUtils.defaultString(info.getPartCodeMemo()));
            info.setUdClothingDictionaryDetailCode(StringUtils.defaultString(info.getUdClothingDictionaryDetailCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新跳码配置基础码表信息
     *
     * @param modifyModelJumpYardSizeDto 更新跳码配置基础码表信息
     * @return 更新跳码配置基础码表信息
     */
    @Override
    public Boolean update(ModelJumpYardSizeModifyDto modifyModelJumpYardSizeDto) {
        ModelJumpYardSize info = ModelJumpYardSizeMapper.INSTANCE.modifyDto2Entity(modifyModelJumpYardSizeDto);
        if (modifyModelJumpYardSizeDto.getIsAutoFillSpecial() != null && modifyModelJumpYardSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelJumpYardSize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelJumpYardSize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除跳码配置基础码表信息
     *
     * @param id 跳码配置基础码表Id
     * @return 删除跳码配置基础码表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelJumpYardSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelJumpYardSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询跳码配置基础码表 信息
     *
     * @param queryModelJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表 信息
     */
    @Override
    public ModelJumpYardSize queryByModel(ModelJumpYardSizeQueryDto queryModelJumpYardSizeDto) {
        QueryWrapper<ModelJumpYardSize> queryWrapper = buildQueryWrapper(queryModelJumpYardSizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据跳码配置基础码表ID查询跳码配置基础码表信息
     *
     * @param id 跳码配置基础码表ID
     * @return 根据跳码配置基础码表ID查询跳码配置基础码表信息
     */
    @Override
    public ModelJumpYardSize queryById(String id) {
        QueryWrapper<ModelJumpYardSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelJumpYardSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询跳码配置基础码表列表（不分页）
     *
     * @param queryModelJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表列表
     */
    @Override
    public List<ModelJumpYardSize> queryList(ModelJumpYardSizeQueryDto queryModelJumpYardSizeDto) {

        // 1、查询跳码配置基础码表列表信息
        return dao.selectList(buildQueryWrapper(queryModelJumpYardSizeDto));
    }


    /**
     * 分页查询跳码配置基础码表列表
     *
     * @param queryModelJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 跳码配置基础码表列表
     */
    @Override
    public PageInfo<ModelJumpYardSizeViewDto> queryModelJumpYardSizePage(ModelJumpYardSizeQueryDto queryModelJumpYardSizeDto) {
        if (queryModelJumpYardSizeDto.getIndex() != null && queryModelJumpYardSizeDto.getSize() != null) {
            PageHelper.startPage(queryModelJumpYardSizeDto.getIndex(), queryModelJumpYardSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询跳码配置基础码表列表信息
        List<ModelJumpYardSize> infoList = dao.selectList(buildQueryWrapper(queryModelJumpYardSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelJumpYardSize> srcPageInfo = new PageInfo<>(infoList);

        return ModelJumpYardSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询跳码配置基础码表条件信息
     *
     * @param queryModelJumpYardSizeDto 查询跳码配置基础码表dto
     * @return 查询跳码配置基础码表条件
     */
    private QueryWrapper<ModelJumpYardSize> buildQueryWrapper(ModelJumpYardSizeQueryDto queryModelJumpYardSizeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelJumpYardSizeDto);
    }
}