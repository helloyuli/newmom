package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelPlushBasicSizeAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelPlushBasicSizeModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelPlushBasicSizeQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelPlushBasicSizeViewDto;
import com.cnatii.mom.pdm.biz.ModelPlushBasicSizeBiz;
import com.cnatii.mom.pdm.dao.ModelPlushBasicSizeDao;
import com.cnatii.mom.pdm.entity.ModelPlushBasicSize;
import com.cnatii.mom.pdm.mapper.ModelPlushBasicSizeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式基码充绒量表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-01-06
 */
@Service
public class ModelPlushBasicSizeBizImpl extends ServiceImpl<ModelPlushBasicSizeDao, ModelPlushBasicSize> implements ModelPlushBasicSizeBiz {

    private final ModelPlushBasicSizeDao dao;

    @Autowired(required = false)
    public ModelPlushBasicSizeBizImpl(ModelPlushBasicSizeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式基码充绒量表信息
     *
     * @param addModelPlushBasicSizeDto 新增款式基码充绒量表信息
     * @return 新增款式基码充绒量表信息
     */
    @Override
    public Boolean add(ModelPlushBasicSizeAddDto addModelPlushBasicSizeDto) {
        ModelPlushBasicSize info = ModelPlushBasicSizeMapper.INSTANCE.addDto2Entity(addModelPlushBasicSizeDto);
        if (addModelPlushBasicSizeDto.getIsAutoFillSpecial() != null && addModelPlushBasicSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelPlushBasicSizeDto.getIsAutoFill() != null && addModelPlushBasicSizeDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setBasicSizeName(StringUtils.defaultString(info.getBasicSizeName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式基码充绒量表信息
     *
     * @param addModelPlushBasicSizeDtoList 批量新增款式基码充绒量表信息
     * @return 批量新增款式基码充绒量表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelPlushBasicSizeAddDto> addModelPlushBasicSizeDtoList) {
        List<ModelPlushBasicSize> infoList = ModelPlushBasicSizeMapper.INSTANCE.addDtoList2Entity(addModelPlushBasicSizeDtoList);
        if (addModelPlushBasicSizeDtoList.get(0).getIsAutoFill() != null && addModelPlushBasicSizeDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelPlushBasicSizeDtoList.get(0).getIsAutoFillSpecial() != null && addModelPlushBasicSizeDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelPlushBasicSize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setBasicSizeName(StringUtils.defaultString(info.getBasicSizeName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式基码充绒量表信息
     *
     * @param modifyModelPlushBasicSizeDto 更新款式基码充绒量表信息
     * @return 更新款式基码充绒量表信息
     */
    @Override
    public Boolean update(ModelPlushBasicSizeModifyDto modifyModelPlushBasicSizeDto) {
        ModelPlushBasicSize info = ModelPlushBasicSizeMapper.INSTANCE.modifyDto2Entity(modifyModelPlushBasicSizeDto);
        if (modifyModelPlushBasicSizeDto.getIsAutoFillSpecial() != null && modifyModelPlushBasicSizeDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelPlushBasicSizeDto.getIsAutoFill() != null && modifyModelPlushBasicSizeDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelPlushBasicSize> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelPlushBasicSize::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式基码充绒量表信息
     *
     * @param id 款式基码充绒量表Id
     * @return 删除款式基码充绒量表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelPlushBasicSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPlushBasicSize::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式基码充绒量表 信息
     *
     * @param queryModelPlushBasicSizeDto 查询款式基码充绒量表dto
     * @return 款式基码充绒量表 信息
     */
    @Override
    public ModelPlushBasicSize queryByModel(ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto) {
        QueryWrapper<ModelPlushBasicSize> queryWrapper = buildQueryWrapper(queryModelPlushBasicSizeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式基码充绒量表ID查询款式基码充绒量表信息
     *
     * @param id 款式基码充绒量表ID
     * @return 根据款式基码充绒量表ID查询款式基码充绒量表信息
     */
    @Override
    public ModelPlushBasicSize queryById(String id) {
        QueryWrapper<ModelPlushBasicSize> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelPlushBasicSize::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式基码充绒量表列表（不分页）
     *
     * @param queryModelPlushBasicSizeDto 查询款式基码充绒量表dto
     * @return 款式基码充绒量表列表
     */
    @Override
    public List<ModelPlushBasicSize> queryList(ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto) {

        // 1、查询款式基码充绒量表列表信息
        return dao.selectList(buildQueryWrapper(queryModelPlushBasicSizeDto));
    }


    /**
     * 分页查询款式基码充绒量表列表
     *
     * @param queryModelPlushBasicSizeDto 查询款式基码充绒量表dto
     * @return 款式基码充绒量表列表
     */
    @Override
    public PageInfo<ModelPlushBasicSizeViewDto> queryModelPlushBasicSizePage(ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto) {
        if (queryModelPlushBasicSizeDto.getIndex() != null && queryModelPlushBasicSizeDto.getSize() != null) {
            PageHelper.startPage(queryModelPlushBasicSizeDto.getIndex(), queryModelPlushBasicSizeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式基码充绒量表列表信息
        List<ModelPlushBasicSize> infoList = dao.selectList(buildQueryWrapper(queryModelPlushBasicSizeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelPlushBasicSize> srcPageInfo = new PageInfo<>(infoList);

        return ModelPlushBasicSizeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询款式基码充绒量表条件信息
     *
     * @param queryModelPlushBasicSizeDto 查询款式基码充绒量表dto
     * @return 查询款式基码充绒量表条件
     */
    private QueryWrapper<ModelPlushBasicSize> buildQueryWrapper(ModelPlushBasicSizeQueryDto queryModelPlushBasicSizeDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelPlushBasicSizeDto);
    }
}
