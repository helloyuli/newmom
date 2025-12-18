package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopAllocationAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopAllocationModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopAllocationQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopAllocationViewDto;
import com.cnatii.mom.product.biz.ModelWorkshopAllocationBiz;
import com.cnatii.mom.product.dao.ModelWorkshopAllocationDao;
import com.cnatii.mom.product.entity.ModelWorkshopAllocation;
import com.cnatii.mom.product.mapper.ModelWorkshopAllocationMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段分配表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-12-07
 */
@Service
public class ModelWorkshopAllocationBizImpl extends ServiceImpl<ModelWorkshopAllocationDao, ModelWorkshopAllocation> implements ModelWorkshopAllocationBiz {

    private final ModelWorkshopAllocationDao dao;

    @Autowired(required = false)
    public ModelWorkshopAllocationBizImpl(ModelWorkshopAllocationDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式-加工方案-工段分配表信息
     *
     * @param addModelWorkshopAllocationDto 新增款式-加工方案-工段分配表信息
     * @return 新增款式-加工方案-工段分配表信息
     */
    @Override
    public Boolean add(ModelWorkshopAllocationAddDto addModelWorkshopAllocationDto) {
        ModelWorkshopAllocation info = ModelWorkshopAllocationMapper.INSTANCE.addDto2Entity(addModelWorkshopAllocationDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setWorkSchemeId(StringUtils.defaultString(info.getWorkSchemeId()));
        info.setAccountUserId(StringUtils.defaultString(info.getAccountUserId()));
        info.setAccountUserName(StringUtils.defaultString(info.getAccountUserName()));
        info.setDataWorkshopCode(StringUtils.defaultString(info.getDataWorkshopCode()));
        info.setDataWorkshopId(StringUtils.defaultString(info.getDataWorkshopId()));
        info.setDataWorkshopName(StringUtils.defaultString(info.getDataWorkshopName()));
        info.setDataWorkshopAbbreviation(StringUtils.defaultString(info.getDataWorkshopAbbreviation()));
        info.setRejectReason(StringUtils.defaultString(info.getRejectReason()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式-加工方案-工段分配表信息
     *
     * @param addModelWorkshopAllocationDtoList 批量新增款式-加工方案-工段分配表信息
     * @return 批量新增款式-加工方案-工段分配表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelWorkshopAllocationAddDto> addModelWorkshopAllocationDtoList) {
        List<ModelWorkshopAllocation> infoList = ModelWorkshopAllocationMapper.INSTANCE.addDtoList2Entity(addModelWorkshopAllocationDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelWorkshopAllocation info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setWorkSchemeId(StringUtils.defaultString(info.getWorkSchemeId()));
            info.setAccountUserId(StringUtils.defaultString(info.getAccountUserId()));
            info.setAccountUserName(StringUtils.defaultString(info.getAccountUserName()));
            info.setDataWorkshopCode(StringUtils.defaultString(info.getDataWorkshopCode()));
            info.setDataWorkshopId(StringUtils.defaultString(info.getDataWorkshopId()));
            info.setDataWorkshopName(StringUtils.defaultString(info.getDataWorkshopName()));
            info.setDataWorkshopAbbreviation(StringUtils.defaultString(info.getDataWorkshopAbbreviation()));
            info.setRejectReason(StringUtils.defaultString(info.getRejectReason()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式-加工方案-工段分配表信息
     *
     * @param modifyModelWorkshopAllocationDto 更新款式-加工方案-工段分配表信息
     * @return 更新款式-加工方案-工段分配表信息
     */
    @Override
    public Boolean update(ModelWorkshopAllocationModifyDto modifyModelWorkshopAllocationDto) {
        ModelWorkshopAllocation info = ModelWorkshopAllocationMapper.INSTANCE.modifyDto2Entity(modifyModelWorkshopAllocationDto);

        UpdateWrapper<ModelWorkshopAllocation> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelWorkshopAllocation::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式-加工方案-工段分配表信息
     *
     * @param id 款式-加工方案-工段分配表Id
     * @return 删除款式-加工方案-工段分配表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelWorkshopAllocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelWorkshopAllocation::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式-加工方案-工段分配表 信息
     *
     * @param queryModelWorkshopAllocationDto 查询款式-加工方案-工段分配表dto
     * @return 款式-加工方案-工段分配表 信息
     */
    @Override
    public ModelWorkshopAllocation queryByModel(ModelWorkshopAllocationQueryDto queryModelWorkshopAllocationDto) {
        QueryWrapper<ModelWorkshopAllocation> queryWrapper = buildQueryWrapper(queryModelWorkshopAllocationDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式-加工方案-工段分配表ID查询款式-加工方案-工段分配表信息
     *
     * @param id 款式-加工方案-工段分配表ID
     * @return 根据款式-加工方案-工段分配表ID查询款式-加工方案-工段分配表信息
     */
    @Override
    public ModelWorkshopAllocation queryById(String id) {
        QueryWrapper<ModelWorkshopAllocation> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelWorkshopAllocation::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式-加工方案-工段分配表列表（不分页）
     *
     * @param queryModelWorkshopAllocationDto 查询款式-加工方案-工段分配表dto
     * @return 款式-加工方案-工段分配表列表
     */
    @Override
    public List<ModelWorkshopAllocation> queryList(ModelWorkshopAllocationQueryDto queryModelWorkshopAllocationDto) {

        // 1、查询款式-加工方案-工段分配表列表信息
        return dao.selectList(buildQueryWrapper(queryModelWorkshopAllocationDto));
    }


    /**
     * 分页查询款式-加工方案-工段分配表列表
     *
     * @param queryModelWorkshopAllocationDto 查询款式-加工方案-工段分配表dto
     * @return 款式-加工方案-工段分配表列表
     */
    @Override
    public PageInfo<ModelWorkshopAllocationViewDto> queryModelWorkshopAllocationPage(ModelWorkshopAllocationQueryDto queryModelWorkshopAllocationDto) {
        if (queryModelWorkshopAllocationDto.getIndex() != null && queryModelWorkshopAllocationDto.getSize() != null) {
            PageHelper.startPage(queryModelWorkshopAllocationDto.getIndex(), queryModelWorkshopAllocationDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式-加工方案-工段分配表列表信息
        List<ModelWorkshopAllocation> infoList = dao.selectList(buildQueryWrapper(queryModelWorkshopAllocationDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelWorkshopAllocation> srcPageInfo = new PageInfo<>(infoList);

        return ModelWorkshopAllocationMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式-加工方案-工段分配表条件信息
     *
     * @param queryModelWorkshopAllocationDto 查询款式-加工方案-工段分配表dto
     * @return 查询款式-加工方案-工段分配表条件
     */
    private QueryWrapper<ModelWorkshopAllocation> buildQueryWrapper(ModelWorkshopAllocationQueryDto queryModelWorkshopAllocationDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryModelWorkshopAllocationDto);
    }
}
