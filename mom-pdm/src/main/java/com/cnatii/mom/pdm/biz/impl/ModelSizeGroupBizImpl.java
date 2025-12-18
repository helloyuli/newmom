package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.ModelSizeGroupAddDto;
import com.cnatii.mom.common.pdm.dto.modify.ModelSizeGroupModifyDto;
import com.cnatii.mom.common.pdm.dto.query.ModelSizeGroupQueryDto;
import com.cnatii.mom.common.pdm.dto.view.ModelSizeGroupViewDto;
import com.cnatii.mom.pdm.biz.ModelSizeGroupBiz;
import com.cnatii.mom.pdm.dao.ModelSizeGroupDao;
import com.cnatii.mom.pdm.entity.ModelSizeGroup;
import com.cnatii.mom.pdm.mapper.ModelSizeGroupMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式尺寸表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class ModelSizeGroupBizImpl extends ServiceImpl<ModelSizeGroupDao, ModelSizeGroup> implements ModelSizeGroupBiz {

    private final ModelSizeGroupDao dao;

    @Autowired(required = false)
    public ModelSizeGroupBizImpl(ModelSizeGroupDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式尺寸表信息
     *
     * @param addModelSizeGroupDto 新增款式尺寸表信息
     * @return 新增款式尺寸表信息
     */
    @Override
    public Boolean add(ModelSizeGroupAddDto addModelSizeGroupDto) {
        ModelSizeGroup info = ModelSizeGroupMapper.INSTANCE.addDto2Entity(addModelSizeGroupDto);
        if (addModelSizeGroupDto.getIsAutoFillSpecial() != null && addModelSizeGroupDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addModelSizeGroupDto.getIsAutoFill() != null && addModelSizeGroupDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setSizeGroupId(StringUtils.defaultString(info.getSizeGroupId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setDetailNo(StringUtils.defaultString(info.getDetailNo()));
        info.setPartName(StringUtils.defaultString(info.getPartName()));
        info.setMeasurementMethhod(StringUtils.defaultString(info.getMeasurementMethhod()));
        info.setSpecificationUnit(StringUtils.defaultString(info.getSpecificationUnit()));
        info.setTolerance(StringUtils.defaultString(info.getTolerance()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式尺寸表信息
     *
     * @param addModelSizeGroupDtoList 批量新增款式尺寸表信息
     * @return 批量新增款式尺寸表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelSizeGroupAddDto> addModelSizeGroupDtoList) {
        List<ModelSizeGroup> infoList = ModelSizeGroupMapper.INSTANCE.addDtoList2Entity(addModelSizeGroupDtoList);
        if (addModelSizeGroupDtoList.get(0).getIsAutoFill() != null && addModelSizeGroupDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addModelSizeGroupDtoList.get(0).getIsAutoFillSpecial() != null && addModelSizeGroupDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ModelSizeGroup info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setSizeGroupId(StringUtils.defaultString(info.getSizeGroupId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setDetailNo(StringUtils.defaultString(info.getDetailNo()));
            info.setPartName(StringUtils.defaultString(info.getPartName()));
            info.setMeasurementMethhod(StringUtils.defaultString(info.getMeasurementMethhod()));
            info.setSpecificationUnit(StringUtils.defaultString(info.getSpecificationUnit()));
            info.setTolerance(StringUtils.defaultString(info.getTolerance()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新款式尺寸表信息
     *
     * @param modifyModelSizeGroupDto 更新款式尺寸表信息
     * @return 更新款式尺寸表信息
     */
    @Override
    public Boolean update(ModelSizeGroupModifyDto modifyModelSizeGroupDto) {
        ModelSizeGroup info = ModelSizeGroupMapper.INSTANCE.modifyDto2Entity(modifyModelSizeGroupDto);
        if (modifyModelSizeGroupDto.getIsAutoFillSpecial() != null && modifyModelSizeGroupDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyModelSizeGroupDto.getIsAutoFill() != null && modifyModelSizeGroupDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelSizeGroup> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelSizeGroup::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式尺寸表信息
     *
     * @param id 款式尺寸表Id
     * @return 删除款式尺寸表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelSizeGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSizeGroup::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式尺寸表 信息
     *
     * @param queryModelSizeGroupDto 查询款式尺寸表dto
     * @return 款式尺寸表 信息
     */
    @Override
    public ModelSizeGroup queryByModel(ModelSizeGroupQueryDto queryModelSizeGroupDto) {
        QueryWrapper<ModelSizeGroup> queryWrapper = buildQueryWrapper(queryModelSizeGroupDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式尺寸表ID查询款式尺寸表信息
     *
     * @param id 款式尺寸表ID
     * @return 根据款式尺寸表ID查询款式尺寸表信息
     */
    @Override
    public ModelSizeGroup queryById(String id) {
        QueryWrapper<ModelSizeGroup> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelSizeGroup::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式尺寸表列表（不分页）
     *
     * @param queryModelSizeGroupDto 查询款式尺寸表dto
     * @return 款式尺寸表列表
     */
    @Override
    public List<ModelSizeGroup> queryList(ModelSizeGroupQueryDto queryModelSizeGroupDto) {

        // 1、查询款式尺寸表列表信息
        return dao.selectList(buildQueryWrapper(queryModelSizeGroupDto));
    }


    /**
     * 分页查询款式尺寸表列表
     *
     * @param queryModelSizeGroupDto 查询款式尺寸表dto
     * @return 款式尺寸表列表
     */
    @Override
    public PageInfo<ModelSizeGroupViewDto> queryModelSizeGroupPage(ModelSizeGroupQueryDto queryModelSizeGroupDto) {
        if (queryModelSizeGroupDto.getIndex() != null && queryModelSizeGroupDto.getSize() != null) {
            PageHelper.startPage(queryModelSizeGroupDto.getIndex(), queryModelSizeGroupDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式尺寸表列表信息
        List<ModelSizeGroup> infoList = dao.selectList(buildQueryWrapper(queryModelSizeGroupDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelSizeGroup> srcPageInfo = new PageInfo<>(infoList);

        return ModelSizeGroupMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式尺寸表条件信息
     *
     * @param queryModelSizeGroupDto 查询款式尺寸表dto
     * @return 查询款式尺寸表条件
     */
    private QueryWrapper<ModelSizeGroup> buildQueryWrapper(ModelSizeGroupQueryDto queryModelSizeGroupDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryModelSizeGroupDto);
    }
}
