package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.pdm.biz.ModelJumpYardBiz;
import com.cnatii.mom.pdm.dao.ModelJumpYardDao;
import com.cnatii.mom.pdm.dto.add.ModelJumpYardAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYard;
import com.cnatii.mom.pdm.mapper.ModelJumpYardMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 跳码配置主表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Service
public class ModelJumpYardBizImpl extends ServiceImpl<ModelJumpYardDao, ModelJumpYard> implements ModelJumpYardBiz {

    private final ModelJumpYardDao dao;

    @Autowired(required = false)
    public ModelJumpYardBizImpl(ModelJumpYardDao dao) {
        this.dao = dao;
    }


    /**
     * 新增跳码配置主表信息
     *
     * @param addModelJumpYardDto 新增跳码配置主表信息
     * @return 新增跳码配置主表信息
     */
    @Override
    public Boolean add(ModelJumpYardAddDto addModelJumpYardDto) {
        ModelJumpYard info = ModelJumpYardMapper.INSTANCE.addDto2Entity(addModelJumpYardDto);
        if (addModelJumpYardDto.getIsAutoFillSpecial() != null && addModelJumpYardDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setBaseSizeTypeDictionaryCode(StringUtils.defaultString(info.getBaseSizeTypeDictionaryCode()));
        info.setBaseSizeTypeDictionaryName(StringUtils.defaultString(info.getBaseSizeTypeDictionaryName()));
        info.setBaseSizeId(StringUtils.defaultString(info.getBaseSizeId()));
        info.setBaseSizeLabel(StringUtils.defaultString(info.getBaseSizeLabel()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增跳码配置主表信息
     *
     * @param addModelJumpYardDtoList 批量新增跳码配置主表信息
     * @return 批量新增跳码配置主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelJumpYardAddDto> addModelJumpYardDtoList) {
        List<ModelJumpYard> infoList = ModelJumpYardMapper.INSTANCE.addDtoList2Entity(addModelJumpYardDtoList);
        if (addModelJumpYardDtoList.get(0).getIsAutoFillSpecial() != null && addModelJumpYardDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelJumpYard info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setBaseSizeTypeDictionaryCode(StringUtils.defaultString(info.getBaseSizeTypeDictionaryCode()));
            info.setBaseSizeTypeDictionaryName(StringUtils.defaultString(info.getBaseSizeTypeDictionaryName()));
            info.setBaseSizeId(StringUtils.defaultString(info.getBaseSizeId()));
            info.setBaseSizeLabel(StringUtils.defaultString(info.getBaseSizeLabel()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新跳码配置主表信息
     *
     * @param modifyModelJumpYardDto 更新跳码配置主表信息
     * @return 更新跳码配置主表信息
     */
    @Override
    public Boolean update(ModelJumpYardModifyDto modifyModelJumpYardDto) {
        ModelJumpYard info = ModelJumpYardMapper.INSTANCE.modifyDto2Entity(modifyModelJumpYardDto);
        if (modifyModelJumpYardDto.getIsAutoFillSpecial() != null && modifyModelJumpYardDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelJumpYard> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelJumpYard::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除跳码配置主表信息
     *
     * @param id 跳码配置主表Id
     * @return 删除跳码配置主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelJumpYard> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelJumpYard::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询跳码配置主表 信息
     *
     * @param queryModelJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表 信息
     */
    @Override
    public ModelJumpYard queryByModel(ModelJumpYardQueryDto queryModelJumpYardDto) {
        QueryWrapper<ModelJumpYard> queryWrapper = buildQueryWrapper(queryModelJumpYardDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据跳码配置主表ID查询跳码配置主表信息
     *
     * @param id 跳码配置主表ID
     * @return 根据跳码配置主表ID查询跳码配置主表信息
     */
    @Override
    public ModelJumpYard queryById(String id) {
        QueryWrapper<ModelJumpYard> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelJumpYard::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询跳码配置主表列表（不分页）
     *
     * @param queryModelJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表列表
     */
    @Override
    public List<ModelJumpYard> queryList(ModelJumpYardQueryDto queryModelJumpYardDto) {

        // 1、查询跳码配置主表列表信息
        return dao.selectList(buildQueryWrapper(queryModelJumpYardDto));
    }


    /**
     * 分页查询跳码配置主表列表
     *
     * @param queryModelJumpYardDto 查询跳码配置主表dto
     * @return 跳码配置主表列表
     */
    @Override
    public PageInfo<ModelJumpYardViewDto> queryModelJumpYardPage(ModelJumpYardQueryDto queryModelJumpYardDto) {
        if (queryModelJumpYardDto.getIndex() != null && queryModelJumpYardDto.getSize() != null) {
            PageHelper.startPage(queryModelJumpYardDto.getIndex(), queryModelJumpYardDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询跳码配置主表列表信息
        List<ModelJumpYard> infoList = dao.selectList(buildQueryWrapper(queryModelJumpYardDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelJumpYard> srcPageInfo = new PageInfo<>(infoList);

        return ModelJumpYardMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询跳码配置主表条件信息
     *
     * @param queryModelJumpYardDto 查询跳码配置主表dto
     * @return 查询跳码配置主表条件
     */
    private QueryWrapper<ModelJumpYard> buildQueryWrapper(ModelJumpYardQueryDto queryModelJumpYardDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelJumpYardDto);
    }
}
