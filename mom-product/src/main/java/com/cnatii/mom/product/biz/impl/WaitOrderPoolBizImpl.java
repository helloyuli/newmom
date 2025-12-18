package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.WaitOrderPoolAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolViewDto;
import com.cnatii.mom.product.biz.WaitOrderPoolBiz;
import com.cnatii.mom.product.dao.WaitOrderPoolDao;
import com.cnatii.mom.product.entity.WaitOrderPool;
import com.cnatii.mom.product.mapper.WaitOrderPoolMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 待排产订单池主表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Service
public class WaitOrderPoolBizImpl extends ServiceImpl<WaitOrderPoolDao, WaitOrderPool> implements WaitOrderPoolBiz {

    private final WaitOrderPoolDao dao;

    @Autowired(required = false)
    public WaitOrderPoolBizImpl(WaitOrderPoolDao dao) {
        this.dao = dao;
    }


    /**
     * 新增待排产订单池主表信息
     *
     * @param addWaitOrderPoolDto 新增待排产订单池主表信息
     * @return 新增待排产订单池主表信息
     */
    @Override
    public Boolean add(WaitOrderPoolAddDto addWaitOrderPoolDto) {
        WaitOrderPool info = WaitOrderPoolMapper.INSTANCE.addDto2Entity(addWaitOrderPoolDto);
        if (addWaitOrderPoolDto.getIsAutoFillSpecial() != null && addWaitOrderPoolDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWaitOrderPoolDto.getIsAutoFill() != null && addWaitOrderPoolDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setWaitOrderPoolIdJoint(StringUtils.defaultString(info.getWaitOrderPoolIdJoint()));
        info.setStageDictionaryDetailNameJoint(StringUtils.defaultString(info.getStageDictionaryDetailNameJoint()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增待排产订单池主表信息
     *
     * @param addWaitOrderPoolDtoList 批量新增待排产订单池主表信息
     * @return 批量新增待排产订单池主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WaitOrderPoolAddDto> addWaitOrderPoolDtoList) {
        List<WaitOrderPool> infoList = WaitOrderPoolMapper.INSTANCE.addDtoList2Entity(addWaitOrderPoolDtoList);
        if (addWaitOrderPoolDtoList.get(0).getIsAutoFill() != null && addWaitOrderPoolDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWaitOrderPoolDtoList.get(0).getIsAutoFillSpecial() != null && addWaitOrderPoolDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WaitOrderPool info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setWaitOrderPoolIdJoint(StringUtils.defaultString(info.getWaitOrderPoolIdJoint()));
            info.setStageDictionaryDetailNameJoint(StringUtils.defaultString(info.getStageDictionaryDetailNameJoint()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新待排产订单池主表信息
     *
     * @param modifyWaitOrderPoolDto 更新待排产订单池主表信息
     * @return 更新待排产订单池主表信息
     */
    @Override
    public Boolean update(WaitOrderPoolModifyDto modifyWaitOrderPoolDto) {
        WaitOrderPool info = WaitOrderPoolMapper.INSTANCE.modifyDto2Entity(modifyWaitOrderPoolDto);
        if (modifyWaitOrderPoolDto.getIsAutoFillSpecial() != null && modifyWaitOrderPoolDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWaitOrderPoolDto.getIsAutoFill() != null && modifyWaitOrderPoolDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WaitOrderPool> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WaitOrderPool::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除待排产订单池主表信息
     *
     * @param id 待排产订单池主表Id
     * @return 删除待排产订单池主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WaitOrderPool> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WaitOrderPool::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询待排产订单池主表 信息
     *
     * @param queryWaitOrderPoolDto 查询待排产订单池主表dto
     * @return 待排产订单池主表 信息
     */
    @Override
    public WaitOrderPool queryByModel(WaitOrderPoolQueryDto queryWaitOrderPoolDto) {
        QueryWrapper<WaitOrderPool> queryWrapper = buildQueryWrapper(queryWaitOrderPoolDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据待排产订单池主表ID查询待排产订单池主表信息
     *
     * @param id 待排产订单池主表ID
     * @return 根据待排产订单池主表ID查询待排产订单池主表信息
     */
    @Override
    public WaitOrderPool queryById(String id) {
        QueryWrapper<WaitOrderPool> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WaitOrderPool::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询待排产订单池主表列表（不分页）
     *
     * @param queryWaitOrderPoolDto 查询待排产订单池主表dto
     * @return 待排产订单池主表列表
     */
    @Override
    public List<WaitOrderPool> queryList(WaitOrderPoolQueryDto queryWaitOrderPoolDto) {

        // 1、查询待排产订单池主表列表信息
        return dao.selectList(buildQueryWrapper(queryWaitOrderPoolDto));
    }


    /**
     * 分页查询待排产订单池主表列表
     *
     * @param queryWaitOrderPoolDto 查询待排产订单池主表dto
     * @return 待排产订单池主表列表
     */
    @Override
    public PageInfo<WaitOrderPoolViewDto> queryWaitOrderPoolPage(WaitOrderPoolQueryDto queryWaitOrderPoolDto) {
        if (queryWaitOrderPoolDto.getIndex() != null && queryWaitOrderPoolDto.getSize() != null) {
            PageHelper.startPage(queryWaitOrderPoolDto.getIndex(), queryWaitOrderPoolDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询待排产订单池主表列表信息
        List<WaitOrderPool> infoList = dao.selectList(buildQueryWrapper(queryWaitOrderPoolDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WaitOrderPool> srcPageInfo = new PageInfo<>(infoList);

        return WaitOrderPoolMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }




    /**
     * 组装查询待排产订单池主表条件信息
     *
     * @param queryWaitOrderPoolDto 查询待排产订单池主表dto
     * @return 查询待排产订单池主表条件
     */
    private QueryWrapper<WaitOrderPool> buildQueryWrapper(WaitOrderPoolQueryDto queryWaitOrderPoolDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryWaitOrderPoolDto);
    }


}
