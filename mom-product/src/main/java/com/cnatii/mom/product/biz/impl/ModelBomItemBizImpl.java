package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ModelBomItemAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelBomItemModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelBomItemQueryDto;
import com.cnatii.mom.common.product.dto.query.ModelBomQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelBomItemViewDto;
import com.cnatii.mom.product.biz.ModelBomItemBiz;
import com.cnatii.mom.product.dao.ModelBomItemDao;
import com.cnatii.mom.product.entity.ModelBom;
import com.cnatii.mom.product.entity.ModelBomItem;
import com.cnatii.mom.product.mapper.ModelBomItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 款式BOM-关联明细 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-09-19
 */
@Service
public class ModelBomItemBizImpl extends ServiceImpl<ModelBomItemDao, ModelBomItem> implements ModelBomItemBiz {

    private final ModelBomItemDao dao;

    @Autowired(required = false)
    public ModelBomItemBizImpl(ModelBomItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式BOM-关联明细信息
     *
     * @param addModelBomItemDto 新增款式BOM-关联明细信息
     * @return 新增款式BOM-关联明细信息
     */
    @Override
    public Boolean add(ModelBomItemAddDto addModelBomItemDto) {
        ModelBomItem info = ModelBomItemMapper.INSTANCE.addDto2Entity(addModelBomItemDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelBomId(StringUtils.defaultString(info.getModelBomId()));
        info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
        info.setColourDictionaryDetailCode(StringUtils.defaultString(info.getColourDictionaryDetailCode()));
        info.setColourDictionaryDetailName(StringUtils.defaultString(info.getColourDictionaryDetailName()));
        info.setColourDictionaryDetailValue(StringUtils.defaultString(info.getColourDictionaryDetailValue()));
        info.setItemColour(StringUtils.defaultString(info.getItemColour()));


        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式BOM-关联明细信息
     *
     * @param addModelBomItemDtoList 批量新增款式BOM-关联明细信息
     * @return 批量新增款式BOM-关联明细信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelBomItemAddDto> addModelBomItemDtoList) {
        List<ModelBomItem> infoList = ModelBomItemMapper.INSTANCE.addDtoList2Entity(addModelBomItemDtoList);

        for (ModelBomItem info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelBomId(StringUtils.defaultString(info.getModelBomId()));
            info.setModelColourGroupId(StringUtils.defaultString(info.getModelColourGroupId()));
            info.setColourDictionaryDetailCode(StringUtils.defaultString(info.getColourDictionaryDetailCode()));
            info.setColourDictionaryDetailName(StringUtils.defaultString(info.getColourDictionaryDetailName()));
            info.setColourDictionaryDetailValue(StringUtils.defaultString(info.getColourDictionaryDetailValue()));
            info.setOldArticleNo(StringUtils.defaultString(info.getOldArticleNo(), info.getColourArticleNo()));
            info.setItemColour(StringUtils.defaultString(info.getItemColour()));
        }
        VOUtil.fillCreateList(infoList);
        this.saveBatch(infoList);
        return true;
    }


    /**
     * 更新款式BOM-关联明细信息
     *
     * @param modifyModelBomItemDto 更新款式BOM-关联明细信息
     * @return 更新款式BOM-关联明细信息
     */
    @Override
    public Boolean update(ModelBomItemModifyDto modifyModelBomItemDto) {
        ModelBomItem info = ModelBomItemMapper.INSTANCE.modifyDto2Entity(modifyModelBomItemDto);

        UpdateWrapper<ModelBomItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelBomItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }

    @Override
    public Boolean batchUpdate(List<ModelBomItemModifyDto> modifyModelBomItemDtoList) {
        List<ModelBomItem> infoList = ModelBomItemMapper.INSTANCE.modifyDtoList2Entity(modifyModelBomItemDtoList);
        LocalDateTime now = LocalDateTime.now();
        int size = infoList.size();
        int count = 0;
        for (ModelBomItem info : infoList) {
            info.setUpdateTime(now);
            count += dao.updateById(info);
        }
        return size == count;
    }


    /**
     * 删除款式BOM-关联明细信息
     *
     * @param id 款式BOM-关联明细Id
     * @return 删除款式BOM-关联明细信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelBomItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelBomItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式BOM-关联明细 信息
     *
     * @param queryModelBomItemDto 查询款式BOM-关联明细dto
     * @return 款式BOM-关联明细 信息
     */
    @Override
    public ModelBomItem queryByModel(ModelBomItemQueryDto queryModelBomItemDto) {
        QueryWrapper<ModelBomItem> queryWrapper = buildQueryWrapper(queryModelBomItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式BOM-关联明细ID查询款式BOM-关联明细信息
     *
     * @param id 款式BOM-关联明细ID
     * @return 根据款式BOM-关联明细ID查询款式BOM-关联明细信息
     */
    @Override
    public ModelBomItem queryById(String id) {
        QueryWrapper<ModelBomItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelBomItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式BOM-关联明细列表（不分页）
     *
     * @param queryModelBomItemDto 查询款式BOM-关联明细dto
     * @return 款式BOM-关联明细列表
     */
    @Override
    public List<ModelBomItem> queryList(ModelBomItemQueryDto queryModelBomItemDto) {

        // 1、查询款式BOM-关联明细列表信息
        return dao.selectList(buildQueryWrapper(queryModelBomItemDto));
    }


    /**
     * 分页查询款式BOM-关联明细列表
     *
     * @param queryModelBomItemDto 查询款式BOM-关联明细dto
     * @return 款式BOM-关联明细列表
     */
    @Override
    public PageInfo<ModelBomItemViewDto> queryModelBomItemPage(ModelBomItemQueryDto queryModelBomItemDto) {
        if (queryModelBomItemDto.getIndex() != null && queryModelBomItemDto.getSize() != null) {
            PageHelper.startPage(queryModelBomItemDto.getIndex(), queryModelBomItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式BOM-关联明细列表信息
        List<ModelBomItem> infoList = dao.selectList(buildQueryWrapper(queryModelBomItemDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelBomItem> srcPageInfo = new PageInfo<>(infoList);

        return ModelBomItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public void deleteByQueryWrapper(QueryWrapper<ModelBomItem> bomItemQueryWrapper) {
        dao.delete(bomItemQueryWrapper);
    }


    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<ModelBomItem> buildQueryWrapper(ModelBomItemQueryDto queryDto) {



        QueryWrapper<ModelBomItem> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryDto,false);
        queryWrapper.orderByAsc("sort");
        return queryWrapper;
    }

}
