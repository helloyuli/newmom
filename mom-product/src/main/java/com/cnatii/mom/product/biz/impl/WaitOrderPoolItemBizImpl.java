package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.WaitOrderPoolItemAddDto;
import com.cnatii.mom.common.product.dto.modify.WaitOrderPoolItemModifyDto;
import com.cnatii.mom.common.product.dto.query.WaitOrderPoolItemQueryDto;
import com.cnatii.mom.common.product.dto.view.WaitOrderPoolItemViewDto;
import com.cnatii.mom.product.biz.WaitOrderPoolItemBiz;
import com.cnatii.mom.product.dao.WaitOrderPoolItemDao;
import com.cnatii.mom.product.entity.WaitOrderPoolItem;
import com.cnatii.mom.product.mapper.WaitOrderPoolItemMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 待排产订单池订单明细表 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2024-05-24
 */
@Service
public class WaitOrderPoolItemBizImpl extends ServiceImpl<WaitOrderPoolItemDao, WaitOrderPoolItem> implements WaitOrderPoolItemBiz {

    private final WaitOrderPoolItemDao dao;

    @Autowired(required = false)
    public WaitOrderPoolItemBizImpl(WaitOrderPoolItemDao dao) {
        this.dao = dao;
    }


    /**
     * 新增待排产订单池订单明细表信息
     *
     * @param addWaitOrderPoolItemDto 新增待排产订单池订单明细表信息
     * @return 新增待排产订单池订单明细表信息
     */
    @Override
    public Boolean add(WaitOrderPoolItemAddDto addWaitOrderPoolItemDto) {
        WaitOrderPoolItem info = WaitOrderPoolItemMapper.INSTANCE.addDto2Entity(addWaitOrderPoolItemDto);
        if (addWaitOrderPoolItemDto.getIsAutoFillSpecial() != null && addWaitOrderPoolItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addWaitOrderPoolItemDto.getIsAutoFill() != null && addWaitOrderPoolItemDto.getIsAutoFill()) {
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
        info.setOrderId(StringUtils.defaultString(info.getOrderId()));
        info.setWaitOrderPoolId(StringUtils.defaultString(info.getWaitOrderPoolId()));
        info.setWaitOrderPoolMergeId(StringUtils.defaultString(info.getWaitOrderPoolMergeId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增待排产订单池订单明细表信息
     *
     * @param addWaitOrderPoolItemDtoList 批量新增待排产订单池订单明细表信息
     * @return 批量新增待排产订单池订单明细表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<WaitOrderPoolItemAddDto> addWaitOrderPoolItemDtoList) {
        List<WaitOrderPoolItem> infoList = WaitOrderPoolItemMapper.INSTANCE.addDtoList2Entity(addWaitOrderPoolItemDtoList);
        if (addWaitOrderPoolItemDtoList.get(0).getIsAutoFill() != null && addWaitOrderPoolItemDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addWaitOrderPoolItemDtoList.get(0).getIsAutoFillSpecial() != null && addWaitOrderPoolItemDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (WaitOrderPoolItem info : infoList) {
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
            info.setOrderId(StringUtils.defaultString(info.getOrderId()));
            info.setWaitOrderPoolId(StringUtils.defaultString(info.getWaitOrderPoolId()));
            info.setWaitOrderPoolMergeId(StringUtils.defaultString(info.getWaitOrderPoolMergeId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新待排产订单池订单明细表信息
     *
     * @param modifyWaitOrderPoolItemDto 更新待排产订单池订单明细表信息
     * @return 更新待排产订单池订单明细表信息
     */
    @Override
    public Boolean update(WaitOrderPoolItemModifyDto modifyWaitOrderPoolItemDto) {
        WaitOrderPoolItem info = WaitOrderPoolItemMapper.INSTANCE.modifyDto2Entity(modifyWaitOrderPoolItemDto);
        if (modifyWaitOrderPoolItemDto.getIsAutoFillSpecial() != null && modifyWaitOrderPoolItemDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyWaitOrderPoolItemDto.getIsAutoFill() != null && modifyWaitOrderPoolItemDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<WaitOrderPoolItem> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(WaitOrderPoolItem::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除待排产订单池订单明细表信息
     *
     * @param id 待排产订单池订单明细表Id
     * @return 删除待排产订单池订单明细表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<WaitOrderPoolItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WaitOrderPoolItem::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询待排产订单池订单明细表 信息
     *
     * @param queryWaitOrderPoolItemDto 查询待排产订单池订单明细表dto
     * @return 待排产订单池订单明细表 信息
     */
    @Override
    public WaitOrderPoolItem queryByModel(WaitOrderPoolItemQueryDto queryWaitOrderPoolItemDto) {
        QueryWrapper<WaitOrderPoolItem> queryWrapper = buildQueryWrapper(queryWaitOrderPoolItemDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据待排产订单池订单明细表ID查询待排产订单池订单明细表信息
     *
     * @param id 待排产订单池订单明细表ID
     * @return 根据待排产订单池订单明细表ID查询待排产订单池订单明细表信息
     */
    @Override
    public WaitOrderPoolItem queryById(String id) {
        QueryWrapper<WaitOrderPoolItem> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(WaitOrderPoolItem::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询待排产订单池订单明细表列表（不分页）
     *
     * @param queryWaitOrderPoolItemDto 查询待排产订单池订单明细表dto
     * @return 待排产订单池订单明细表列表
     */
    @Override
    public List<WaitOrderPoolItem> queryList(WaitOrderPoolItemQueryDto queryWaitOrderPoolItemDto) {

        // 1、查询待排产订单池订单明细表列表信息
        return dao.selectList(buildQueryWrapper(queryWaitOrderPoolItemDto));
    }


    /**
     * 分页查询待排产订单池订单明细表列表
     *
     * @param queryWaitOrderPoolItemDto 查询待排产订单池订单明细表dto
     * @return 待排产订单池订单明细表列表
     */
    @Override
    public PageInfo<WaitOrderPoolItemViewDto> queryWaitOrderPoolItemPage(WaitOrderPoolItemQueryDto queryWaitOrderPoolItemDto) {
        if (queryWaitOrderPoolItemDto.getIndex() != null && queryWaitOrderPoolItemDto.getSize() != null) {
            PageHelper.startPage(queryWaitOrderPoolItemDto.getIndex(), queryWaitOrderPoolItemDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询待排产订单池订单明细表列表信息
        List<WaitOrderPoolItem> infoList = dao.selectList(buildQueryWrapper(queryWaitOrderPoolItemDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<WaitOrderPoolItem> srcPageInfo = new PageInfo<>(infoList);

        return WaitOrderPoolItemMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public Integer sumOrderNumByModel(WaitOrderPoolItemQueryDto queryDto) {
        return dao.sumOrderNumByModel(queryDto);
    }


    /**
     * 组装查询待排产订单池订单明细表条件信息
     *
     * @param queryWaitOrderPoolItemDto 查询待排产订单池订单明细表dto
     * @return 查询待排产订单池订单明细表条件
     */
    private QueryWrapper<WaitOrderPoolItem> buildQueryWrapper(WaitOrderPoolItemQueryDto queryWaitOrderPoolItemDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryWaitOrderPoolItemDto);
    }
}
