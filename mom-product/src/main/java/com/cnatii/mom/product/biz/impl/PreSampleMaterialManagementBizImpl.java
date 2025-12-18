package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.PreSampleMaterialManagementAddDto;
import com.cnatii.mom.common.product.dto.modify.PreSampleMaterialManagementModifyDto;
import com.cnatii.mom.common.product.dto.query.PreSampleMaterialManagementQueryDto;
import com.cnatii.mom.common.product.dto.view.PreSampleMaterialManagementViewDto;
import com.cnatii.mom.product.biz.PreSampleMaterialManagementBiz;
import com.cnatii.mom.product.dao.PreSampleMaterialManagementDao;
import com.cnatii.mom.product.entity.PreSampleMaterialManagement;
import com.cnatii.mom.product.mapper.PreSampleMaterialManagementMapper;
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
 * 封样物料管理 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2025-10-14
 */
@Service
public class PreSampleMaterialManagementBizImpl extends ServiceImpl<PreSampleMaterialManagementDao, PreSampleMaterialManagement> implements PreSampleMaterialManagementBiz {

    private final PreSampleMaterialManagementDao dao;

    @Autowired(required = false)
    public PreSampleMaterialManagementBizImpl(PreSampleMaterialManagementDao dao) {
        this.dao = dao;
    }


    /**
     * 新增封样物料管理信息
     *
     * @param addPreSampleMaterialManagementDto 新增封样物料管理信息
     * @return 新增封样物料管理信息
     */
    @Override
    public Boolean add(PreSampleMaterialManagementAddDto addPreSampleMaterialManagementDto) {
        PreSampleMaterialManagement info = PreSampleMaterialManagementMapper.INSTANCE.addDto2Entity(addPreSampleMaterialManagementDto);
        if (addPreSampleMaterialManagementDto.getIsAutoFillSpecial() != null && addPreSampleMaterialManagementDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setPreJobId(StringUtils.defaultString(info.getPreJobId()));
        info.setModelBomId(StringUtils.defaultString(info.getModelBomId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setPartCode(StringUtils.defaultString(info.getPartCode()));
        info.setUsedPart(StringUtils.defaultString(info.getUsedPart()));
        info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
        info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
        info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
        info.setMaterialColor(StringUtils.defaultString(info.getMaterialColor()));
        info.setOneAmountUsed(StringUtils.defaultString(info.getOneAmountUsed()));
        info.setColorGroupUsed(StringUtils.defaultString(info.getColorGroupUsed()));
        info.setSpecifyCylinderNumber(StringUtils.defaultString(info.getSpecifyCylinderNumber()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增封样物料管理信息
     *
     * @param addPreSampleMaterialManagementDtoList 批量新增封样物料管理信息
     * @return 批量新增封样物料管理信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<PreSampleMaterialManagementAddDto> addPreSampleMaterialManagementDtoList) {
        List<PreSampleMaterialManagement> infoList = PreSampleMaterialManagementMapper.INSTANCE.addDtoList2Entity(addPreSampleMaterialManagementDtoList);
        if (addPreSampleMaterialManagementDtoList.get(0).getIsAutoFillSpecial() != null && addPreSampleMaterialManagementDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (PreSampleMaterialManagement info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setPreJobId(StringUtils.defaultString(info.getPreJobId()));
            info.setModelBomId(StringUtils.defaultString(info.getModelBomId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setPartCode(StringUtils.defaultString(info.getPartCode()));
            info.setUsedPart(StringUtils.defaultString(info.getUsedPart()));
            info.setMaterialType(StringUtils.defaultString(info.getMaterialType()));
            info.setMaterialCode(StringUtils.defaultString(info.getMaterialCode()));
            info.setMaterialName(StringUtils.defaultString(info.getMaterialName()));
            info.setMaterialColor(StringUtils.defaultString(info.getMaterialColor()));
            info.setOneAmountUsed(StringUtils.defaultString(info.getOneAmountUsed()));
            info.setColorGroupUsed(StringUtils.defaultString(info.getColorGroupUsed()));
            info.setSpecifyCylinderNumber(StringUtils.defaultString(info.getSpecifyCylinderNumber()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新封样物料管理信息
     *
     * @param modifyPreSampleMaterialManagementDto 更新封样物料管理信息
     * @return 更新封样物料管理信息
     */
    @Override
    public Boolean update(PreSampleMaterialManagementModifyDto modifyPreSampleMaterialManagementDto) {
        PreSampleMaterialManagement info = PreSampleMaterialManagementMapper.INSTANCE.modifyDto2Entity(modifyPreSampleMaterialManagementDto);
        if (modifyPreSampleMaterialManagementDto.getIsAutoFillSpecial() != null && modifyPreSampleMaterialManagementDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<PreSampleMaterialManagement> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(PreSampleMaterialManagement::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除封样物料管理信息
     *
     * @param id 封样物料管理Id
     * @return 删除封样物料管理信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<PreSampleMaterialManagement> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreSampleMaterialManagement::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询封样物料管理 信息
     *
     * @param queryPreSampleMaterialManagementDto 查询封样物料管理dto
     * @return 封样物料管理 信息
     */
    @Override
    public PreSampleMaterialManagement queryByModel(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto) {
        QueryWrapper<PreSampleMaterialManagement> queryWrapper = buildQueryWrapper(queryPreSampleMaterialManagementDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据封样物料管理ID查询封样物料管理信息
     *
     * @param id 封样物料管理ID
     * @return 根据封样物料管理ID查询封样物料管理信息
     */
    @Override
    public PreSampleMaterialManagement queryById(String id) {
        QueryWrapper<PreSampleMaterialManagement> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(PreSampleMaterialManagement::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询封样物料管理列表（不分页）
     *
     * @param queryPreSampleMaterialManagementDto 查询封样物料管理dto
     * @return 封样物料管理列表
     */
    @Override
    public List<PreSampleMaterialManagement> queryList(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto) {

        // 1、查询封样物料管理列表信息
        return dao.selectList(buildQueryWrapper(queryPreSampleMaterialManagementDto));
    }


    /**
     * 分页查询封样物料管理列表
     *
     * @param queryPreSampleMaterialManagementDto 查询封样物料管理dto
     * @return 封样物料管理列表
     */
    @Override
    public PageInfo<PreSampleMaterialManagementViewDto> queryPreSampleMaterialManagementPage(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto) {
        if (queryPreSampleMaterialManagementDto.getIndex() != null && queryPreSampleMaterialManagementDto.getSize() != null) {
            PageHelper.startPage(queryPreSampleMaterialManagementDto.getIndex(), queryPreSampleMaterialManagementDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询封样物料管理列表信息
        List<PreSampleMaterialManagement> infoList = dao.selectList(buildQueryWrapper(queryPreSampleMaterialManagementDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<PreSampleMaterialManagement> srcPageInfo = new PageInfo<>(infoList);

        return PreSampleMaterialManagementMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询封样物料管理条件信息
     *
     * @param queryPreSampleMaterialManagementDto 查询封样物料管理dto
     * @return 查询封样物料管理条件
     */
    private QueryWrapper<PreSampleMaterialManagement> buildQueryWrapper(PreSampleMaterialManagementQueryDto queryPreSampleMaterialManagementDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryPreSampleMaterialManagementDto);
    }
}