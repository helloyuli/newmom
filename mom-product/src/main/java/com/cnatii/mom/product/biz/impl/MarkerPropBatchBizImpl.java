package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.add.MarkerPropBatchAddDto;
import com.cnatii.mom.common.product.dto.modify.MarkerPropBatchModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropBatchQueryDto;
import com.cnatii.mom.common.product.dto.view.MarkerPropBatchViewDto;
import com.cnatii.mom.product.biz.MarkerPropBatchBiz;
import com.cnatii.mom.product.dao.MarkerPropBatchDao;
import com.cnatii.mom.product.entity.MarkerPropBatch;
import com.cnatii.mom.product.mapper.MarkerPropBatchMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 唛架配比批次表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-25
 */
@Service
public class MarkerPropBatchBizImpl extends ServiceImpl<MarkerPropBatchDao, MarkerPropBatch> implements MarkerPropBatchBiz {

    private final MarkerPropBatchDao dao;

    @Autowired(required = false)
    public MarkerPropBatchBizImpl(MarkerPropBatchDao dao) {
        this.dao = dao;
    }


    /**
     * 新增唛架配比批次表信息
     *
     * @param addMarkerPropBatchDto 新增唛架配比批次表信息
     * @return 新增唛架配比批次表信息
     */
    @Override
    public Boolean add(MarkerPropBatchAddDto addMarkerPropBatchDto) {
        MarkerPropBatch info = MarkerPropBatchMapper.INSTANCE.addDto2Entity(addMarkerPropBatchDto);

        info.setId(StringUtils.defaultString(info.getId()));
        
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setBatchNo(StringUtils.defaultString(info.getBatchNo()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增唛架配比批次表信息
     *
     * @param addMarkerPropBatchDtoList 批量新增唛架配比批次表信息
     * @return 批量新增唛架配比批次表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MarkerPropBatchAddDto> addMarkerPropBatchDtoList) {
        List<MarkerPropBatch> infoList = MarkerPropBatchMapper.INSTANCE.addDtoList2Entity(addMarkerPropBatchDtoList);

        int size = infoList.size();
        int count = 0;
        for (MarkerPropBatch info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setBatchNo(StringUtils.defaultString(info.getBatchNo()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新唛架配比批次表信息
     *
     * @param modifyMarkerPropBatchDto 更新唛架配比批次表信息
     * @return 更新唛架配比批次表信息
     */
    @Override
    public Boolean update(MarkerPropBatchModifyDto modifyMarkerPropBatchDto) {
        MarkerPropBatch info = MarkerPropBatchMapper.INSTANCE.modifyDto2Entity(modifyMarkerPropBatchDto);

        UpdateWrapper<MarkerPropBatch> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MarkerPropBatch::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除唛架配比批次表信息
     *
     * @param id 唛架配比批次表Id
     * @return 删除唛架配比批次表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MarkerPropBatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerPropBatch::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询唛架配比批次表 信息
     *
     * @param queryMarkerPropBatchDto 查询唛架配比批次表dto
     * @return 唛架配比批次表 信息
     */
    @Override
    public MarkerPropBatch queryByModel(MarkerPropBatchQueryDto queryMarkerPropBatchDto) {
        QueryWrapper<MarkerPropBatch> queryWrapper = buildQueryWrapper(queryMarkerPropBatchDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据唛架配比批次表ID查询唛架配比批次表信息
     *
     * @param id 唛架配比批次表ID
     * @return 根据唛架配比批次表ID查询唛架配比批次表信息
     */
    @Override
    public MarkerPropBatch queryById(String id) {
        QueryWrapper<MarkerPropBatch> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MarkerPropBatch::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询唛架配比批次表列表（不分页）
     *
     * @param queryMarkerPropBatchDto 查询唛架配比批次表dto
     * @return 唛架配比批次表列表
     */
    @Override
    public List<MarkerPropBatch> queryList(MarkerPropBatchQueryDto queryMarkerPropBatchDto) {

        // 1、查询唛架配比批次表列表信息
        return dao.selectList(buildQueryWrapper(queryMarkerPropBatchDto));
    }


    /**
     * 分页查询唛架配比批次表列表
     *
     * @param queryMarkerPropBatchDto 查询唛架配比批次表dto
     * @return 唛架配比批次表列表
     */
    @Override
    public PageInfo<MarkerPropBatchViewDto> queryMarkerPropBatchPage(MarkerPropBatchQueryDto queryMarkerPropBatchDto) {
        if (queryMarkerPropBatchDto.getIndex() != null && queryMarkerPropBatchDto.getSize() != null) {
            PageHelper.startPage(queryMarkerPropBatchDto.getIndex(), queryMarkerPropBatchDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询唛架配比批次表列表信息
        List<MarkerPropBatch> infoList = dao.selectList(buildQueryWrapper(queryMarkerPropBatchDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MarkerPropBatch> srcPageInfo = new PageInfo<>(infoList);

        return MarkerPropBatchMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询明细条件信息
     * @param queryDto
     * @return
     */
    private QueryWrapper<MarkerPropBatch> buildQueryWrapper(MarkerPropBatchQueryDto queryDto) {
        QueryWrapper<MarkerPropBatch> queryWrapper = QueryWrapperUtil.buildQueryWrapperNoSort(queryDto);
        //排序处理
        if (queryDto.getIsAsc()) {
            queryWrapper.orderByAsc("create_time");
        }
        return queryWrapper;
    }

}
