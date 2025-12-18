package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushFillingAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushFillingModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushFillingQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushFillingViewDto;
import com.cnatii.mom.pdm.biz.ModelPlushFillingBiz;
import com.cnatii.mom.pdm.dao.ModelPlushFillingDao;
import com.cnatii.mom.pdm.entity.ModelPlushFilling;
import com.cnatii.mom.pdm.mapper.ModelPlushFillingMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式详情充绒表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@Service
public class ModelPlushFillingBizImpl extends ServiceImpl<ModelPlushFillingDao, ModelPlushFilling> implements ModelPlushFillingBiz {

    private final ModelPlushFillingDao dao;

    @Autowired(required = false)
    public ModelPlushFillingBizImpl(ModelPlushFillingDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式详情充绒表信息
     *
     * @param addModelPlushFillingDto 新增款式详情充绒表信息
     * @return 新增款式详情充绒表信息
     */
    @Override
    public Boolean add(ModelPlushFillingAddDto addModelPlushFillingDto) {
        ModelPlushFilling info = ModelPlushFillingMapper.INSTANCE.addDto2Entity(addModelPlushFillingDto);
        if (addModelPlushFillingDto.getIsAutoFillSpecial() != null && addModelPlushFillingDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelPlushFillingDto.getIsAutoFill() != null && addModelPlushFillingDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setNumber(StringUtils.defaultString(info.getNumber()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式详情充绒表信息
     *
     * @param addModelPlushFillingDtoList 批量新增款式详情充绒表信息
     * @return 批量新增款式详情充绒表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelPlushFillingAddDto> addModelPlushFillingDtoList) {
        List<ModelPlushFilling> infoList = ModelPlushFillingMapper.INSTANCE.addDtoList2Entity(addModelPlushFillingDtoList);
        if (addModelPlushFillingDtoList.get(0).getIsAutoFill() != null && addModelPlushFillingDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelPlushFillingDtoList.get(0).getIsAutoFillSpecial() != null && addModelPlushFillingDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelPlushFilling info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setNumber(StringUtils.defaultString(info.getNumber()));
            info.setSort(info.getSort());

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式详情充绒表信息
     *
     * @param modifyModelPlushFillingDto 更新款式详情充绒表信息
     * @return 更新款式详情充绒表信息
     */
    @Override
    public Boolean update(ModelPlushFillingModifyDto modifyModelPlushFillingDto) {
        ModelPlushFilling info = ModelPlushFillingMapper.INSTANCE.modifyDto2Entity(modifyModelPlushFillingDto);
        if (modifyModelPlushFillingDto.getIsAutoFillSpecial() != null && modifyModelPlushFillingDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelPlushFillingDto.getIsAutoFill() != null && modifyModelPlushFillingDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelPlushFilling> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelPlushFilling::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式详情充绒表信息
     *
     * @param id 款式详情充绒表Id
     * @return 删除款式详情充绒表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelPlushFilling> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPlushFilling::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式详情充绒表 信息
     *
     * @param queryModelPlushFillingDto 查询款式详情充绒表dto
     * @return 款式详情充绒表 信息
     */
    @Override
    public ModelPlushFilling queryByModel(ModelPlushFillingQueryDto queryModelPlushFillingDto) {
        QueryWrapper<ModelPlushFilling> queryWrapper = buildQueryWrapper(queryModelPlushFillingDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式详情充绒表ID查询款式详情充绒表信息
     *
     * @param id 款式详情充绒表ID
     * @return 根据款式详情充绒表ID查询款式详情充绒表信息
     */
    @Override
    public ModelPlushFilling queryById(String id) {
        QueryWrapper<ModelPlushFilling> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPlushFilling::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式详情充绒表列表（不分页）
     *
     * @param queryModelPlushFillingDto 查询款式详情充绒表dto
     * @return 款式详情充绒表列表
     */
    @Override
    public List<ModelPlushFilling> queryList(ModelPlushFillingQueryDto queryModelPlushFillingDto) {

        // 1、查询款式详情充绒表列表信息
        return dao.selectList(buildQueryWrapper(queryModelPlushFillingDto));
    }


    /**
     * 分页查询款式详情充绒表列表
     *
     * @param queryModelPlushFillingDto 查询款式详情充绒表dto
     * @return 款式详情充绒表列表
     */
    @Override
    public PageInfo<ModelPlushFillingViewDto> queryModelPlushFillingPage(ModelPlushFillingQueryDto queryModelPlushFillingDto) {
        if (queryModelPlushFillingDto.getIndex() != null && queryModelPlushFillingDto.getSize() != null) {
            PageHelper.startPage(queryModelPlushFillingDto.getIndex(), queryModelPlushFillingDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式详情充绒表列表信息
        List<ModelPlushFilling> infoList = dao.selectList(buildQueryWrapper(queryModelPlushFillingDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelPlushFilling> srcPageInfo = new PageInfo<>(infoList);

        return ModelPlushFillingMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式详情充绒表条件信息
     *
     * @param queryModelPlushFillingDto 查询款式详情充绒表dto
     * @return 查询款式详情充绒表条件
     */
    private QueryWrapper<ModelPlushFilling> buildQueryWrapper(ModelPlushFillingQueryDto queryModelPlushFillingDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelPlushFillingDto);
    }
}
