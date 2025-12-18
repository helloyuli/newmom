package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.crop.dto.query.InstructFormMarkerPropQueryDto;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.query.MaterialPickingDetailQueryDto;
import com.cnatii.mom.common.product.dto.add.InstructCropAddDto;
import com.cnatii.mom.common.product.dto.modify.InstructCropModifyDto;
import com.cnatii.mom.common.product.dto.query.InstructCropQueryDto;
import com.cnatii.mom.common.product.dto.view.InstructCropViewDto;
import com.cnatii.mom.product.biz.InstructCropBiz;
import com.cnatii.mom.product.dao.InstructCropDao;
import com.cnatii.mom.product.entity.InstructCrop;
import com.cnatii.mom.product.mapper.InstructCropMapper;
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
 * 裁剪指令单主表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Service
public class InstructCropBizImpl extends ServiceImpl<InstructCropDao, InstructCrop> implements InstructCropBiz {

    private final InstructCropDao dao;

    @Autowired(required = false)
    public InstructCropBizImpl(InstructCropDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁剪指令单主表信息
     *
     * @param addInstructCropDto 新增裁剪指令单主表信息
     * @return 新增裁剪指令单主表信息
     */
    @Override
    public Boolean add(InstructCropAddDto addInstructCropDto) {
        InstructCrop info = InstructCropMapper.INSTANCE.addDto2Entity(addInstructCropDto);
        if (addInstructCropDto.getIsAutoFillSpecial() != null && addInstructCropDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setInstructCropCode(StringUtils.defaultString(info.getInstructCropCode()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setOrderBatch(StringUtils.defaultString(info.getOrderBatch()));
        info.setOrderBatchName(StringUtils.defaultString(info.getOrderBatchName()));
        info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁剪指令单主表信息
     *
     * @param addInstructCropDtoList 批量新增裁剪指令单主表信息
     * @return 批量新增裁剪指令单主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<InstructCropAddDto> addInstructCropDtoList) {
        List<InstructCrop> infoList = InstructCropMapper.INSTANCE.addDtoList2Entity(addInstructCropDtoList);
        if (addInstructCropDtoList.get(0).getIsAutoFillSpecial() != null && addInstructCropDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (InstructCrop info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setInstructCropCode(StringUtils.defaultString(info.getInstructCropCode()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setOrderBatch(StringUtils.defaultString(info.getOrderBatch()));
            info.setOrderBatchName(StringUtils.defaultString(info.getOrderBatchName()));
            info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁剪指令单主表信息
     *
     * @param modifyInstructCropDto 更新裁剪指令单主表信息
     * @return 更新裁剪指令单主表信息
     */
    @Override
    public Boolean update(InstructCropModifyDto modifyInstructCropDto) {
        InstructCrop info = InstructCropMapper.INSTANCE.modifyDto2Entity(modifyInstructCropDto);
        if (modifyInstructCropDto.getIsAutoFillSpecial() != null && modifyInstructCropDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<InstructCrop> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(InstructCrop::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁剪指令单主表信息
     *
     * @param id 裁剪指令单主表Id
     * @return 删除裁剪指令单主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<InstructCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructCrop::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁剪指令单主表 信息
     *
     * @param queryInstructCropDto 查询裁剪指令单主表dto
     * @return 裁剪指令单主表 信息
     */
    @Override
    public InstructCrop queryByModel(InstructCropQueryDto queryInstructCropDto) {
        QueryWrapper<InstructCrop> queryWrapper = buildQueryWrapper(queryInstructCropDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁剪指令单主表ID查询裁剪指令单主表信息
     *
     * @param id 裁剪指令单主表ID
     * @return 根据裁剪指令单主表ID查询裁剪指令单主表信息
     */
    @Override
    public InstructCrop queryById(String id) {
        QueryWrapper<InstructCrop> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(InstructCrop::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁剪指令单主表列表（不分页）
     *
     * @param queryInstructCropDto 查询裁剪指令单主表dto
     * @return 裁剪指令单主表列表
     */
    @Override
    public List<InstructCrop> queryList(InstructCropQueryDto queryInstructCropDto) {

        // 1、查询裁剪指令单主表列表信息
        return dao.selectList(buildQueryWrapper(queryInstructCropDto));
    }


    /**
     * 分页查询裁剪指令单主表列表
     *
     * @param queryInstructCropDto 查询裁剪指令单主表dto
     * @return 裁剪指令单主表列表
     */
    @Override
    public PageInfo<InstructCropViewDto> queryInstructCropPage(InstructCropQueryDto queryInstructCropDto) {
        if (queryInstructCropDto.getIndex() != null && queryInstructCropDto.getSize() != null) {
            PageHelper.startPage(queryInstructCropDto.getIndex(), queryInstructCropDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁剪指令单主表列表信息
        List<InstructCrop> infoList = dao.selectList(buildQueryWrapper(queryInstructCropDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<InstructCrop> srcPageInfo = new PageInfo<>(infoList);

        return InstructCropMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public int totalCount(InstructCropQueryDto queryDto) {
        QueryWrapper<InstructCrop> queryWrapper = new QueryWrapper<>();


        if (StrUtil.isNotBlank(queryDto.getModelId())) {
            queryWrapper.eq("model_id", queryDto.getModelId());
        }
        if (StrUtil.isNotBlank(queryDto.getModelCode())) {
            queryWrapper.eq("model_code", queryDto.getModelCode());
        }
        // 创建时间条件
        if (queryDto.getStartCreateTime() != null) {
            queryWrapper.ge("create_time", queryDto.getStartCreateTime());
        }
        if (queryDto.getEndCreateTime() != null) {
            queryWrapper.le("create_time", queryDto.getEndCreateTime());
        }

        return dao.totalCount(queryWrapper);
    }


    /**
     * 组装查询明细条件信息
     * @param queryInstructCropDto
     * @return
     */
    private QueryWrapper<InstructCrop> buildQueryWrapper(InstructCropQueryDto queryInstructCropDto) {
      return QueryWrapperUtil.buildQueryWrapper(queryInstructCropDto);
    }

}
