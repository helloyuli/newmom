package com.cnatii.mom.pdm.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.pdm.biz.ModelJumpYardSizeDetailBiz;
import com.cnatii.mom.pdm.dao.ModelJumpYardSizeDetailDao;
import com.cnatii.mom.pdm.dto.add.ModelJumpYardSizeDetailAddDto;
import com.cnatii.mom.pdm.dto.modify.ModelJumpYardSizeDetailModifyDto;
import com.cnatii.mom.pdm.dto.query.ModelJumpYardSizeDetailQueryDto;
import com.cnatii.mom.pdm.dto.view.ModelJumpYardSizeDetailViewDto;
import com.cnatii.mom.pdm.entity.ModelJumpYardSizeDetail;
import com.cnatii.mom.pdm.mapper.ModelJumpYardSizeDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 跳码配置基础码详情表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-08-07
 */
@Service
public class ModelJumpYardSizeDetailBizImpl extends ServiceImpl<ModelJumpYardSizeDetailDao, ModelJumpYardSizeDetail> implements ModelJumpYardSizeDetailBiz {

    private final ModelJumpYardSizeDetailDao dao;

    @Autowired(required = false)
    public ModelJumpYardSizeDetailBizImpl(ModelJumpYardSizeDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增跳码配置基础码详情表信息
     *
     * @param addModelJumpYardSizeDetailDto 新增跳码配置基础码详情表信息
     * @return 新增跳码配置基础码详情表信息
     */
    @Override
    public Boolean add(ModelJumpYardSizeDetailAddDto addModelJumpYardSizeDetailDto) {
        ModelJumpYardSizeDetail info = ModelJumpYardSizeDetailMapper.INSTANCE.addDto2Entity(addModelJumpYardSizeDetailDto);
        if (addModelJumpYardSizeDetailDto.getIsAutoFillSpecial() != null && addModelJumpYardSizeDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setJumpYardId(StringUtils.defaultString(info.getJumpYardId()));
        info.setJumpYardSizeId(StringUtils.defaultString(info.getJumpYardSizeId()));
        info.setSizeLabel(StringUtils.defaultString(info.getSizeLabel()));
        info.setSizeData(StringUtils.defaultString(info.getSizeData()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增跳码配置基础码详情表信息
     *
     * @param addModelJumpYardSizeDetailDtoList 批量新增跳码配置基础码详情表信息
     * @return 批量新增跳码配置基础码详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelJumpYardSizeDetailAddDto> addModelJumpYardSizeDetailDtoList) {
        List<ModelJumpYardSizeDetail> infoList = ModelJumpYardSizeDetailMapper.INSTANCE.addDtoList2Entity(addModelJumpYardSizeDetailDtoList);
        if (addModelJumpYardSizeDetailDtoList.get(0).getIsAutoFillSpecial() != null && addModelJumpYardSizeDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ModelJumpYardSizeDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setJumpYardId(StringUtils.defaultString(info.getJumpYardId()));
            info.setJumpYardSizeId(StringUtils.defaultString(info.getJumpYardSizeId()));
            info.setSizeLabel(StringUtils.defaultString(info.getSizeLabel()));
            info.setSizeData(StringUtils.defaultString(info.getSizeData()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新跳码配置基础码详情表信息
     *
     * @param modifyModelJumpYardSizeDetailDto 更新跳码配置基础码详情表信息
     * @return 更新跳码配置基础码详情表信息
     */
    @Override
    public Boolean update(ModelJumpYardSizeDetailModifyDto modifyModelJumpYardSizeDetailDto) {
        ModelJumpYardSizeDetail info = ModelJumpYardSizeDetailMapper.INSTANCE.modifyDto2Entity(modifyModelJumpYardSizeDetailDto);
        if (modifyModelJumpYardSizeDetailDto.getIsAutoFillSpecial() != null && modifyModelJumpYardSizeDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ModelJumpYardSizeDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelJumpYardSizeDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除跳码配置基础码详情表信息
     *
     * @param id 跳码配置基础码详情表Id
     * @return 删除跳码配置基础码详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelJumpYardSizeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelJumpYardSizeDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询跳码配置基础码详情表 信息
     *
     * @param queryModelJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表 信息
     */
    @Override
    public ModelJumpYardSizeDetail queryByModel(ModelJumpYardSizeDetailQueryDto queryModelJumpYardSizeDetailDto) {
        QueryWrapper<ModelJumpYardSizeDetail> queryWrapper = buildQueryWrapper(queryModelJumpYardSizeDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据跳码配置基础码详情表ID查询跳码配置基础码详情表信息
     *
     * @param id 跳码配置基础码详情表ID
     * @return 根据跳码配置基础码详情表ID查询跳码配置基础码详情表信息
     */
    @Override
    public ModelJumpYardSizeDetail queryById(String id) {
        QueryWrapper<ModelJumpYardSizeDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelJumpYardSizeDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询跳码配置基础码详情表列表（不分页）
     *
     * @param queryModelJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表列表
     */
    @Override
    public List<ModelJumpYardSizeDetail> queryList(ModelJumpYardSizeDetailQueryDto queryModelJumpYardSizeDetailDto) {

        // 1、查询跳码配置基础码详情表列表信息
        return dao.selectList(buildQueryWrapper(queryModelJumpYardSizeDetailDto));
    }


    /**
     * 分页查询跳码配置基础码详情表列表
     *
     * @param queryModelJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 跳码配置基础码详情表列表
     */
    @Override
    public PageInfo<ModelJumpYardSizeDetailViewDto> queryModelJumpYardSizeDetailPage(ModelJumpYardSizeDetailQueryDto queryModelJumpYardSizeDetailDto) {
        if (queryModelJumpYardSizeDetailDto.getIndex() != null && queryModelJumpYardSizeDetailDto.getSize() != null) {
            PageHelper.startPage(queryModelJumpYardSizeDetailDto.getIndex(), queryModelJumpYardSizeDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询跳码配置基础码详情表列表信息
        List<ModelJumpYardSizeDetail> infoList = dao.selectList(buildQueryWrapper(queryModelJumpYardSizeDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelJumpYardSizeDetail> srcPageInfo = new PageInfo<>(infoList);

        return ModelJumpYardSizeDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询跳码配置基础码详情表条件信息
     *
     * @param queryModelJumpYardSizeDetailDto 查询跳码配置基础码详情表dto
     * @return 查询跳码配置基础码详情表条件
     */
    private QueryWrapper<ModelJumpYardSizeDetail> buildQueryWrapper(ModelJumpYardSizeDetailQueryDto queryModelJumpYardSizeDetailDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelJumpYardSizeDetailDto);
    }
}