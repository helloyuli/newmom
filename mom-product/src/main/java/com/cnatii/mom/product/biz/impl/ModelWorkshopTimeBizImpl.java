package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.ModelWorkshopTimeAddDto;
import com.cnatii.mom.common.product.dto.modify.ModelWorkshopTimeModifyDto;
import com.cnatii.mom.common.product.dto.query.ModelWorkshopTimeQueryDto;
import com.cnatii.mom.common.product.dto.view.ModelWorkshopTimeViewDto;
import com.cnatii.mom.product.biz.ModelWorkshopTimeBiz;
import com.cnatii.mom.product.dao.ModelWorkshopTimeDao;
import com.cnatii.mom.product.entity.ModelWorkshopTime;
import com.cnatii.mom.product.mapper.ModelWorkshopTimeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 款式-加工方案-工段时间 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2023-11-15
 */
@Service
public class ModelWorkshopTimeBizImpl extends ServiceImpl<ModelWorkshopTimeDao, ModelWorkshopTime> implements ModelWorkshopTimeBiz {

    private final ModelWorkshopTimeDao dao;

    @Autowired(required = false)
    public ModelWorkshopTimeBizImpl(ModelWorkshopTimeDao dao) {
        this.dao = dao;
    }


    /**
     * 新增款式-加工方案-工段时间信息
     *
     * @param addModelWorkshopTimeDto 新增款式-加工方案-工段时间信息
     * @return 新增款式-加工方案-工段时间信息
     */
    @Override
    public Boolean add(ModelWorkshopTimeAddDto addModelWorkshopTimeDto) {
        ModelWorkshopTime info = ModelWorkshopTimeMapper.INSTANCE.addDto2Entity(addModelWorkshopTimeDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setWorkSchemeId(StringUtils.defaultString(info.getWorkSchemeId()));
        info.setDataWorkshopId(StringUtils.defaultString(info.getDataWorkshopId()));
        info.setDataWorkshopName(StringUtils.defaultString(info.getDataWorkshopName()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增款式-加工方案-工段时间信息
     *
     * @param addModelWorkshopTimeDtoList 批量新增款式-加工方案-工段时间信息
     * @return 批量新增款式-加工方案-工段时间信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ModelWorkshopTimeAddDto> addModelWorkshopTimeDtoList) {
        List<ModelWorkshopTime> infoList = ModelWorkshopTimeMapper.INSTANCE.addDtoList2Entity(addModelWorkshopTimeDtoList);

        int size = infoList.size();
        int count = 0;
        for (ModelWorkshopTime info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setWorkSchemeId(StringUtils.defaultString(info.getWorkSchemeId()));
            info.setDataWorkshopId(StringUtils.defaultString(info.getDataWorkshopId()));
            info.setDataWorkshopName(StringUtils.defaultString(info.getDataWorkshopName()));

            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新款式-加工方案-工段时间信息
     *
     * @param modifyModelWorkshopTimeDto 更新款式-加工方案-工段时间信息
     * @return 更新款式-加工方案-工段时间信息
     */
    @Override
    public Boolean update(ModelWorkshopTimeModifyDto modifyModelWorkshopTimeDto) {
        ModelWorkshopTime info = ModelWorkshopTimeMapper.INSTANCE.modifyDto2Entity(modifyModelWorkshopTimeDto);

        UpdateWrapper<ModelWorkshopTime> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ModelWorkshopTime::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除款式-加工方案-工段时间信息
     *
     * @param id 款式-加工方案-工段时间Id
     * @return 删除款式-加工方案-工段时间信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ModelWorkshopTime> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelWorkshopTime::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询款式-加工方案-工段时间 信息
     *
     * @param queryModelWorkshopTimeDto 查询款式-加工方案-工段时间dto
     * @return 款式-加工方案-工段时间 信息
     */
    @Override
    public ModelWorkshopTime queryByModel(ModelWorkshopTimeQueryDto queryModelWorkshopTimeDto) {
        QueryWrapper<ModelWorkshopTime> queryWrapper = buildQueryWrapper(queryModelWorkshopTimeDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据款式-加工方案-工段时间ID查询款式-加工方案-工段时间信息
     *
     * @param id 款式-加工方案-工段时间ID
     * @return 根据款式-加工方案-工段时间ID查询款式-加工方案-工段时间信息
     */
    @Override
    public ModelWorkshopTime queryById(String id) {
        QueryWrapper<ModelWorkshopTime> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ModelWorkshopTime::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询款式-加工方案-工段时间列表（不分页）
     *
     * @param queryModelWorkshopTimeDto 查询款式-加工方案-工段时间dto
     * @return 款式-加工方案-工段时间列表
     */
    @Override
    public List<ModelWorkshopTime> queryList(ModelWorkshopTimeQueryDto queryModelWorkshopTimeDto) {

        // 1、查询款式-加工方案-工段时间列表信息
        return dao.selectList(buildQueryWrapper(queryModelWorkshopTimeDto));
    }


    /**
     * 分页查询款式-加工方案-工段时间列表
     *
     * @param queryModelWorkshopTimeDto 查询款式-加工方案-工段时间dto
     * @return 款式-加工方案-工段时间列表
     */
    @Override
    public PageInfo<ModelWorkshopTimeViewDto> queryModelWorkshopTimePage(ModelWorkshopTimeQueryDto queryModelWorkshopTimeDto) {
        if (queryModelWorkshopTimeDto.getIndex() != null && queryModelWorkshopTimeDto.getSize() != null) {
            PageHelper.startPage(queryModelWorkshopTimeDto.getIndex(), queryModelWorkshopTimeDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询款式-加工方案-工段时间列表信息
        List<ModelWorkshopTime> infoList = dao.selectList(buildQueryWrapper(queryModelWorkshopTimeDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ModelWorkshopTime> srcPageInfo = new PageInfo<>(infoList);

        return ModelWorkshopTimeMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询款式-加工方案-工段时间条件信息
     *
     * @param queryModelWorkshopTimeDto 查询款式-加工方案-工段时间dto
     * @return 查询款式-加工方案-工段时间条件
     */
    private QueryWrapper<ModelWorkshopTime> buildQueryWrapper(ModelWorkshopTimeQueryDto queryModelWorkshopTimeDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryModelWorkshopTimeDto);
    }
}
