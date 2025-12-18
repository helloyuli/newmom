package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ProductCropPlanAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductCropPlanModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductCropPlanQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductCropPlanViewDto;
import com.cnatii.mom.product.biz.CropPlanBiz;
import com.cnatii.mom.product.dao.CropPlanDao;
import com.cnatii.mom.product.entity.CropPlan;
import com.cnatii.mom.product.mapper.CropPlanMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 裁剪计划主表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Service
public class CropPlanBizImpl extends ServiceImpl<CropPlanDao, CropPlan> implements CropPlanBiz {

    private final CropPlanDao dao;

    @Autowired(required = false)
    public CropPlanBizImpl(CropPlanDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪计划主表信息
     *
     * @param addCropPlanDto 新增裁剪计划主表信息
     * @return 新增裁剪计划主表信息
     */
    @Override
    public String add(ProductCropPlanAddDto addCropPlanDto) {
        CropPlan info = CropPlanMapper.INSTANCE.addDto2Entity(addCropPlanDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setCropCode(StringUtils.defaultString(info.getCropCode()));
        info.setOriginPlanId(StringUtils.defaultString(info.getOriginPlanId()));
        info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
        info.setInstructFormCode(StringUtils.defaultString(info.getInstructFormCode()));


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增裁剪计划主表信息
     *
     * @param addCropPlanDtoList 批量新增裁剪计划主表信息
     * @return 批量新增裁剪计划主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProductCropPlanAddDto> addCropPlanDtoList) {
        List<CropPlan> infoList = CropPlanMapper.INSTANCE.addDtoList2Entity(addCropPlanDtoList);

        int size = infoList.size();
        int count = 0;
        for (CropPlan info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setCropCode(StringUtils.defaultString(info.getCropCode()));
            info.setInstructFormId(StringUtils.defaultString(info.getInstructFormId()));
            info.setInstructFormCode(StringUtils.defaultString(info.getInstructFormCode()));
            info.setOriginPlanId(StringUtils.defaultString(info.getOriginPlanId()));
            info.setCreator(StringUtils.defaultString(info.getCreator()));
            info.setCreateName(StringUtils.defaultString(info.getCreateName()));
            info.setUpdater(StringUtils.defaultString(info.getUpdater()));
            info.setUpdateName(StringUtils.defaultString(info.getUpdateName()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新裁剪计划主表信息
     *
     * @param modifyCropPlanDto 更新裁剪计划主表信息
     * @return 更新裁剪计划主表信息
     */
    @Override
    public Boolean update(ProductCropPlanModifyDto modifyCropPlanDto) {
        CropPlan info = CropPlanMapper.INSTANCE.modifyDto2Entity(modifyCropPlanDto);

        UpdateWrapper<CropPlan> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(CropPlan::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪计划主表信息
     *
     * @param id 裁剪计划主表Id
     * @return 删除裁剪计划主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<CropPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CropPlan::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪计划主表 信息
     *
     * @param queryCropPlanDto 查询裁剪计划主表dto
     * @return 裁剪计划主表 信息
     */
    @Override
    public CropPlan queryByModel(ProductCropPlanQueryDto queryCropPlanDto) {
        QueryWrapper<CropPlan> queryWrapper = buildQueryWrapper(queryCropPlanDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪计划主表ID查询裁剪计划主表信息
     *
     * @param id 裁剪计划主表ID
     * @return 根据裁剪计划主表ID查询裁剪计划主表信息
     */
    @Override
    public CropPlan queryById(String id) {
        QueryWrapper<CropPlan> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(CropPlan::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪计划主表列表（不分页）
     *
     * @param queryCropPlanDto 查询裁剪计划主表dto
     * @return 裁剪计划主表列表
     */
    @Override
    public List<CropPlan> queryList(ProductCropPlanQueryDto queryCropPlanDto) {

        // 1、查询裁剪计划主表列表信息
        return dao.selectList(buildQueryWrapper(queryCropPlanDto));
    }


    /**
     * 分页查询裁剪计划主表列表
     *
     * @param queryCropPlanDto 查询裁剪计划主表dto
     * @return 裁剪计划主表列表
     */
    @Override
    public PageInfo<ProductCropPlanViewDto> queryCropPlanPage(ProductCropPlanQueryDto queryCropPlanDto) {
        if (queryCropPlanDto.getIndex() != null && queryCropPlanDto.getSize() != null) {
            PageHelper.startPage(queryCropPlanDto.getIndex(), queryCropPlanDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪计划主表列表信息
        List<CropPlan> infoList = dao.selectList(buildQueryWrapper(queryCropPlanDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<CropPlan> srcPageInfo = new PageInfo<>(infoList);

        return CropPlanMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁剪计划主表条件信息
     *
     * @param queryCropPlanDto 查询裁剪计划主表dto
     * @return 查询裁剪计划主表条件
     */
    private QueryWrapper<CropPlan> buildQueryWrapper(ProductCropPlanQueryDto queryCropPlanDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryCropPlanDto);
    }
}
