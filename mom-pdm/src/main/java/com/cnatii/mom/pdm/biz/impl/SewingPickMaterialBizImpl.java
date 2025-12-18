package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.pdm.dto.add.SewingPickMaterialAddDto;
import com.cnatii.mom.common.pdm.dto.modify.SewingPickMaterialModifyDto;
import com.cnatii.mom.common.pdm.dto.query.SewingPickMaterialQueryDto;
import com.cnatii.mom.common.pdm.dto.view.SewingPickMaterialViewDto;
import com.cnatii.mom.pdm.biz.SewingPickMaterialBiz;
import com.cnatii.mom.pdm.dao.SewingPickMaterialDao;
import com.cnatii.mom.pdm.entity.SewingPickMaterial;
import com.cnatii.mom.pdm.mapper.SewingPickMaterialMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 领料缝制表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-06-25
 */
@Service
public class SewingPickMaterialBizImpl extends ServiceImpl<SewingPickMaterialDao, SewingPickMaterial> implements SewingPickMaterialBiz {

    private final SewingPickMaterialDao dao;

    @Autowired(required = false)
    public SewingPickMaterialBizImpl(SewingPickMaterialDao dao) {
        this.dao = dao;
    }


    /**
     * 新增领料缝制表信息
     *
     * @param addSewingPickMaterialDto 新增领料缝制表信息
     * @return 新增领料缝制表信息
     */
    @Override
    public Boolean add(SewingPickMaterialAddDto addSewingPickMaterialDto) {
        SewingPickMaterial info = SewingPickMaterialMapper.INSTANCE.addDto2Entity(addSewingPickMaterialDto);
        if (addSewingPickMaterialDto.getIsAutoFillSpecial() != null && addSewingPickMaterialDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addSewingPickMaterialDto.getIsAutoFill() != null && addSewingPickMaterialDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
        info.setModelBarcodeId(StringUtils.defaultString(info.getModelBarcodeId()));
        info.setMaterialIssurerId(StringUtils.defaultString(info.getMaterialIssurerId()));
        info.setMaterialIssurerName(StringUtils.defaultString(info.getMaterialIssurerName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增领料缝制表信息
     *
     * @param addSewingPickMaterialDtoList 批量新增领料缝制表信息
     * @return 批量新增领料缝制表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<SewingPickMaterialAddDto> addSewingPickMaterialDtoList) {
        List<SewingPickMaterial> infoList = SewingPickMaterialMapper.INSTANCE.addDtoList2Entity(addSewingPickMaterialDtoList);
        if (addSewingPickMaterialDtoList.get(0).getIsAutoFill() != null && addSewingPickMaterialDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addSewingPickMaterialDtoList.get(0).getIsAutoFillSpecial() != null && addSewingPickMaterialDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (SewingPickMaterial info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSampleingTaskId(StringUtils.defaultString(info.getSampleingTaskId()));
            info.setMaterialIssurerId(StringUtils.defaultString(info.getMaterialIssurerId()));
            info.setMaterialIssurerName(StringUtils.defaultString(info.getMaterialIssurerName()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新领料缝制表信息
     *
     * @param modifySewingPickMaterialDto 更新领料缝制表信息
     * @return 更新领料缝制表信息
     */
    @Override
    public Boolean update(SewingPickMaterialModifyDto modifySewingPickMaterialDto) {
        SewingPickMaterial info = SewingPickMaterialMapper.INSTANCE.modifyDto2Entity(modifySewingPickMaterialDto);
        if (modifySewingPickMaterialDto.getIsAutoFillSpecial() != null && modifySewingPickMaterialDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifySewingPickMaterialDto.getIsAutoFill() != null && modifySewingPickMaterialDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<SewingPickMaterial> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(SewingPickMaterial::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除领料缝制表信息
     *
     * @param id 领料缝制表Id
     * @return 删除领料缝制表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<SewingPickMaterial> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SewingPickMaterial::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询领料缝制表 信息
     *
     * @param querySewingPickMaterialDto 查询领料缝制表dto
     * @return 领料缝制表 信息
     */
    @Override
    public SewingPickMaterial queryByModel(SewingPickMaterialQueryDto querySewingPickMaterialDto) {
        QueryWrapper<SewingPickMaterial> queryWrapper = buildQueryWrapper(querySewingPickMaterialDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据领料缝制表ID查询领料缝制表信息
     *
     * @param id 领料缝制表ID
     * @return 根据领料缝制表ID查询领料缝制表信息
     */
    @Override
    public SewingPickMaterial queryById(String id) {
        QueryWrapper<SewingPickMaterial> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(SewingPickMaterial::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询领料缝制表列表（不分页）
     *
     * @param querySewingPickMaterialDto 查询领料缝制表dto
     * @return 领料缝制表列表
     */
    @Override
    public List<SewingPickMaterial> queryList(SewingPickMaterialQueryDto querySewingPickMaterialDto) {

        // 1、查询领料缝制表列表信息
        return dao.selectList(buildQueryWrapper(querySewingPickMaterialDto));
    }


    /**
     * 分页查询领料缝制表列表
     *
     * @param querySewingPickMaterialDto 查询领料缝制表dto
     * @return 领料缝制表列表
     */
    @Override
    public PageInfo<SewingPickMaterialViewDto> querySewingPickMaterialPage(SewingPickMaterialQueryDto querySewingPickMaterialDto) {
        if (querySewingPickMaterialDto.getIndex() != null && querySewingPickMaterialDto.getSize() != null) {
            PageHelper.startPage(querySewingPickMaterialDto.getIndex(), querySewingPickMaterialDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询领料缝制表列表信息
        List<SewingPickMaterial> infoList = dao.selectList(buildQueryWrapper(querySewingPickMaterialDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<SewingPickMaterial> srcPageInfo = new PageInfo<>(infoList);

        return SewingPickMaterialMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询领料缝制表条件信息
     *
     * @param querySewingPickMaterialDto 查询领料缝制表dto
     * @return 查询领料缝制表条件
     */
    private QueryWrapper<SewingPickMaterial> buildQueryWrapper(SewingPickMaterialQueryDto querySewingPickMaterialDto) {


        return QueryWrapperUtil.buildQueryWrapper(querySewingPickMaterialDto);
    }
}
