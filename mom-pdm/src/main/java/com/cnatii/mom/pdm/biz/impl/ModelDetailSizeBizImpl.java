package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelDetailSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelDetailSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelDetailSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelDetailSizeViewDto;
import com.cnatii.mom.pdm.biz.ModelDetailSizeBiz;
import com.cnatii.mom.pdm.dao.ModelDetailSizeDao;
import com.cnatii.mom.pdm.entity.ModelDetailSize;
import com.cnatii.mom.pdm.mapper.ModelDetailSizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式细码表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelDetailSizeBizImpl extends ServiceImpl<ModelDetailSizeDao, ModelDetailSize> implements ModelDetailSizeBiz {

    private final ModelDetailSizeDao dao;

    @Autowired(required = false)
    public ModelDetailSizeBizImpl(ModelDetailSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式细码表信息
     *
     * @param addModelDetailSizeDto 新增款式细码表信息
     * @return 新增款式细码表信息
     */
    @Override
    public Boolean add(ModelDetailSizeAddDto addModelDetailSizeDto) {
        ModelDetailSize info = ModelDetailSizeMapper.INSTANCE.addDto2Entity(addModelDetailSizeDto);
        if (addModelDetailSizeDto.getIsAutoFillSpecial() != null && addModelDetailSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelDetailSizeDto.getIsAutoFill() != null && addModelDetailSizeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
        info.setColorName(StringUtils.defaultString(info.getColorName()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式细码表信息
     *
     * @param addModelDetailSizeDtoList 批量新增款式细码表信息
     * @return 批量新增款式细码表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelDetailSizeAddDto> addModelDetailSizeDtoList) {
        List<ModelDetailSize> infoList = ModelDetailSizeMapper.INSTANCE.addDtoList2Entity(addModelDetailSizeDtoList);
        if (addModelDetailSizeDtoList.get(0).getIsAutoFill() != null && addModelDetailSizeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelDetailSizeDtoList.get(0).getIsAutoFillSpecial() != null && addModelDetailSizeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelDetailSize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setColorGroupId(StringUtils.defaultString(info.getColorGroupId()));
            info.setColorName(StringUtils.defaultString(info.getColorName()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasure(StringUtils.defaultString(info.getMeasure()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式细码表信息
     *
     * @param modifyModelDetailSizeDto 更新款式细码表信息
     * @return 更新款式细码表信息
     */
    @Override
    public Boolean update(ModelDetailSizeModifyDto modifyModelDetailSizeDto) {
        ModelDetailSize info = ModelDetailSizeMapper.INSTANCE.modifyDto2Entity(modifyModelDetailSizeDto);
        if (modifyModelDetailSizeDto.getIsAutoFillSpecial() != null && modifyModelDetailSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelDetailSizeDto.getIsAutoFill() != null && modifyModelDetailSizeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelDetailSize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelDetailSize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式细码表信息
     *
     * @param id 款式细码表Id
     * @return 删除款式细码表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelDetailSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDetailSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式细码表 信息
     *
     * @param queryModelDetailSizeDto 查询款式细码表dto
     * @return 款式细码表 信息
     */
    @Override
    public ModelDetailSize queryByModel(ModelDetailSizeQueryDto queryModelDetailSizeDto) {
        QueryWrapper<ModelDetailSize> queryWrapper = buildQueryWrapper(queryModelDetailSizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式细码表ID查询款式细码表信息
     *
     * @param id 款式细码表ID
     * @return 根据款式细码表ID查询款式细码表信息
     */
    @Override
    public ModelDetailSize queryById(String id) {
        QueryWrapper<ModelDetailSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelDetailSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式细码表列表（不分页）
     *
     * @param queryModelDetailSizeDto 查询款式细码表dto
     * @return 款式细码表列表
     */
    @Override
    public List<ModelDetailSize> queryList(ModelDetailSizeQueryDto queryModelDetailSizeDto) {

        // 1、查询款式细码表列表信息
        return dao.selectList(buildQueryWrapper(queryModelDetailSizeDto));
    }


    /**
     * 分页查询款式细码表列表
     *
     * @param queryModelDetailSizeDto 查询款式细码表dto
     * @return 款式细码表列表
     */
    @Override
    public PageInfo<ModelDetailSizeViewDto> queryModelDetailSizePage(ModelDetailSizeQueryDto queryModelDetailSizeDto) {
        if (queryModelDetailSizeDto.getIndex() != null && queryModelDetailSizeDto.getSize() != null) {
            PageHelper.startPage(queryModelDetailSizeDto.getIndex(), queryModelDetailSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式细码表列表信息
        List<ModelDetailSize> infoList = dao.selectList(buildQueryWrapper(queryModelDetailSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelDetailSize> srcPageInfo = new PageInfo<>(infoList);

        return ModelDetailSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Boolean batchDelete(List<String> idList) {
        QueryWrapper<ModelDetailSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(ModelDetailSize::getId, idList);
        return dao.delete(queryWrapper) > 0;
    }


    /**
     * 组装查询款式细码表条件信息
     *
     * @param queryModelDetailSizeDto 查询款式细码表dto
     * @return 查询款式细码表条件
     */
    private QueryWrapper<ModelDetailSize> buildQueryWrapper(ModelDetailSizeQueryDto queryModelDetailSizeDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelDetailSizeDto);
    }
}
