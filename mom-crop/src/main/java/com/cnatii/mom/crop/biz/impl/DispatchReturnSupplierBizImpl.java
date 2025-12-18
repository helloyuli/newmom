package com.cnatii.mom.crop.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.crop.dto.add.DispatchReturnSupplierAddDto;
import com.cnatii.mom.common.crop.dto.modify.DispatchReturnSupplierModifyDto;
import com.cnatii.mom.common.crop.dto.query.DispatchReturnSupplierQueryDto;
import com.cnatii.mom.common.crop.dto.view.DispatchReturnSupplierViewDto;
import com.cnatii.mom.crop.biz.DispatchReturnSupplierBiz;
import com.cnatii.mom.crop.dao.DispatchReturnSupplierDao;
import com.cnatii.mom.crop.entity.DispatchReturnSupplier;
import com.cnatii.mom.crop.mapper.DispatchReturnSupplierMapper;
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
 * 裁片验片退供应商 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Service
public class DispatchReturnSupplierBizImpl extends ServiceImpl<DispatchReturnSupplierDao, DispatchReturnSupplier> implements DispatchReturnSupplierBiz {

    private final DispatchReturnSupplierDao dao;

    @Autowired(required = false)
    public DispatchReturnSupplierBizImpl(DispatchReturnSupplierDao dao) {
        this.dao = dao;
    }


    /**
     * 新增裁片验片退供应商信息
     *
     * @param addDispatchReturnSupplierDto 新增裁片验片退供应商信息
     * @return 新增裁片验片退供应商信息
     */
    @Override
    public Boolean add(DispatchReturnSupplierAddDto addDispatchReturnSupplierDto) {
        DispatchReturnSupplier info = DispatchReturnSupplierMapper.INSTANCE.addDto2Entity(addDispatchReturnSupplierDto);
        if (addDispatchReturnSupplierDto.getIsAutoFillSpecial() != null && addDispatchReturnSupplierDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));
        info.setColor(StringUtils.defaultString(info.getColor()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
        info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
        info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
        info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));
        info.setCode(StringUtils.defaultString(info.getCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增裁片验片退供应商信息
     *
     * @param addDispatchReturnSupplierDtoList 批量新增裁片验片退供应商信息
     * @return 批量新增裁片验片退供应商信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DispatchReturnSupplierAddDto> addDispatchReturnSupplierDtoList) {
        List<DispatchReturnSupplier> infoList = DispatchReturnSupplierMapper.INSTANCE.addDtoList2Entity(addDispatchReturnSupplierDtoList);
        if (addDispatchReturnSupplierDtoList.get(0).getIsAutoFillSpecial() != null && addDispatchReturnSupplierDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (DispatchReturnSupplier info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setInstructFormPrintId(StringUtils.defaultString(info.getInstructFormPrintId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));
            info.setColor(StringUtils.defaultString(info.getColor()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setModelPartId(StringUtils.defaultString(info.getModelPartId()));
            info.setModelPartCode(StringUtils.defaultString(info.getModelPartCode()));
            info.setModelPartName(StringUtils.defaultString(info.getModelPartName()));
            info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
            info.setCustomerName(StringUtils.defaultString(info.getCustomerName()));
            info.setCode(StringUtils.defaultString(info.getCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新裁片验片退供应商信息
     *
     * @param modifyDispatchReturnSupplierDto 更新裁片验片退供应商信息
     * @return 更新裁片验片退供应商信息
     */
    @Override
    public Boolean update(DispatchReturnSupplierModifyDto modifyDispatchReturnSupplierDto) {
        DispatchReturnSupplier info = DispatchReturnSupplierMapper.INSTANCE.modifyDto2Entity(modifyDispatchReturnSupplierDto);
        if (modifyDispatchReturnSupplierDto.getIsAutoFillSpecial() != null && modifyDispatchReturnSupplierDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<DispatchReturnSupplier> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(DispatchReturnSupplier::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除裁片验片退供应商信息
     *
     * @param id 裁片验片退供应商Id
     * @return 删除裁片验片退供应商信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<DispatchReturnSupplier> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DispatchReturnSupplier::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询裁片验片退供应商 信息
     *
     * @param queryDispatchReturnSupplierDto 查询裁片验片退供应商dto
     * @return 裁片验片退供应商 信息
     */
    @Override
    public DispatchReturnSupplier queryByModel(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto) {
        QueryWrapper<DispatchReturnSupplier> queryWrapper = buildQueryWrapper(queryDispatchReturnSupplierDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据裁片验片退供应商ID查询裁片验片退供应商信息
     *
     * @param id 裁片验片退供应商ID
     * @return 根据裁片验片退供应商ID查询裁片验片退供应商信息
     */
    @Override
    public DispatchReturnSupplier queryById(String id) {
        QueryWrapper<DispatchReturnSupplier> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(DispatchReturnSupplier::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询裁片验片退供应商列表（不分页）
     *
     * @param queryDispatchReturnSupplierDto 查询裁片验片退供应商dto
     * @return 裁片验片退供应商列表
     */
    @Override
    public List<DispatchReturnSupplier> queryList(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto) {

        // 1、查询裁片验片退供应商列表信息
        return dao.selectList(buildQueryWrapper(queryDispatchReturnSupplierDto));
    }


    /**
     * 分页查询裁片验片退供应商列表
     *
     * @param queryDispatchReturnSupplierDto 查询裁片验片退供应商dto
     * @return 裁片验片退供应商列表
     */
    @Override
    public PageInfo<DispatchReturnSupplierViewDto> queryDispatchReturnSupplierPage(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto) {
        if (queryDispatchReturnSupplierDto.getIndex() != null && queryDispatchReturnSupplierDto.getSize() != null) {
            PageHelper.startPage(queryDispatchReturnSupplierDto.getIndex(), queryDispatchReturnSupplierDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询裁片验片退供应商列表信息
        List<DispatchReturnSupplier> infoList = dao.selectList(buildQueryWrapper(queryDispatchReturnSupplierDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<DispatchReturnSupplier> srcPageInfo = new PageInfo<>(infoList);

        return DispatchReturnSupplierMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询裁片验片退供应商条件信息
     *
     * @param queryDispatchReturnSupplierDto 查询裁片验片退供应商dto
     * @return 查询裁片验片退供应商条件
     */
    private QueryWrapper<DispatchReturnSupplier> buildQueryWrapper(DispatchReturnSupplierQueryDto queryDispatchReturnSupplierDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDispatchReturnSupplierDto);
    }
}