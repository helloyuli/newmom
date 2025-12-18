package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.MakingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.MakingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.MakingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.MakingOrderViewDto;
import com.cnatii.mom.product.biz.MakingOrderBiz;
import com.cnatii.mom.product.dao.MakingOrderDao;
import com.cnatii.mom.product.entity.MakingOrder;
import com.cnatii.mom.product.mapper.MakingOrderMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 生产制单表 服务实现类
 * </p>
 *
 * @author hucj
 * @since 2025-11-04
 */
@Service
public class MakingOrderBizImpl extends ServiceImpl<MakingOrderDao, MakingOrder> implements MakingOrderBiz {

    private final MakingOrderDao dao;

    @Autowired(required = false)
    public MakingOrderBizImpl(MakingOrderDao dao) {
        this.dao = dao;
    }


    /**
     * 新增生产制单表信息
     *
     * @param addMakingOrderDto 新增生产制单表信息
     * @return 新增生产制单表信息
     */
    @Override
    public Boolean add(MakingOrderAddDto addMakingOrderDto) {
        MakingOrder info = MakingOrderMapper.INSTANCE.addDto2Entity(addMakingOrderDto);
        if (addMakingOrderDto.getIsAutoFillSpecial() != null && addMakingOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setMakingNumber(StringUtils.defaultString(info.getMakingNumber()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
        info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
        info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
        info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setProcessVersion(StringUtils.defaultString(info.getProcessVersion()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setBrandId(StringUtils.defaultString(info.getBrandId()));
        info.setBrandName(StringUtils.defaultString(info.getBrandName()));
        info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
        info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增生产制单表信息
     *
     * @param addMakingOrderDtoList 批量新增生产制单表信息
     * @return 批量新增生产制单表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<MakingOrderAddDto> addMakingOrderDtoList) {
        List<MakingOrder> infoList = MakingOrderMapper.INSTANCE.addDtoList2Entity(addMakingOrderDtoList);
        if (addMakingOrderDtoList.get(0).getIsAutoFillSpecial() != null && addMakingOrderDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (MakingOrder info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMakingNumber(StringUtils.defaultString(info.getMakingNumber()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setStyleClassifyId(StringUtils.defaultString(info.getStyleClassifyId()));
            info.setStyleClassifyName(StringUtils.defaultString(info.getStyleClassifyName()));
            info.setStageDictionaryDetailName(StringUtils.defaultString(info.getStageDictionaryDetailName()));
            info.setStageDictionaryDetailCode(StringUtils.defaultString(info.getStageDictionaryDetailCode()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setProcessVersion(StringUtils.defaultString(info.getProcessVersion()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setBrandId(StringUtils.defaultString(info.getBrandId()));
            info.setBrandName(StringUtils.defaultString(info.getBrandName()));
            info.setQuarterDictionaryDetailName(StringUtils.defaultString(info.getQuarterDictionaryDetailName()));
            info.setQuarterDictionaryDetailCode(StringUtils.defaultString(info.getQuarterDictionaryDetailCode()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新生产制单表信息
     *
     * @param modifyMakingOrderDto 更新生产制单表信息
     * @return 更新生产制单表信息
     */
    @Override
    public Boolean update(MakingOrderModifyDto modifyMakingOrderDto) {
        MakingOrder info = MakingOrderMapper.INSTANCE.modifyDto2Entity(modifyMakingOrderDto);
        if (modifyMakingOrderDto.getIsAutoFillSpecial() != null && modifyMakingOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<MakingOrder> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(MakingOrder::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除生产制单表信息
     *
     * @param id 生产制单表Id
     * @return 删除生产制单表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<MakingOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MakingOrder::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询生产制单表 信息
     *
     * @param queryMakingOrderDto 查询生产制单表dto
     * @return 生产制单表 信息
     */
    @Override
    public MakingOrder queryByModel(MakingOrderQueryDto queryMakingOrderDto) {
        QueryWrapper<MakingOrder> queryWrapper = buildQueryWrapper(queryMakingOrderDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据生产制单表ID查询生产制单表信息
     *
     * @param id 生产制单表ID
     * @return 根据生产制单表ID查询生产制单表信息
     */
    @Override
    public MakingOrder queryById(String id) {
        QueryWrapper<MakingOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(MakingOrder::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询生产制单表列表（不分页）
     *
     * @param queryMakingOrderDto 查询生产制单表dto
     * @return 生产制单表列表
     */
    @Override
    public List<MakingOrder> queryList(MakingOrderQueryDto queryMakingOrderDto) {

        // 1、查询生产制单表列表信息
        return dao.selectList(buildQueryWrapper(queryMakingOrderDto));
    }


    /**
     * 分页查询生产制单表列表
     *
     * @param queryMakingOrderDto 查询生产制单表dto
     * @return 生产制单表列表
     */
    @Override
    public PageInfo<MakingOrderViewDto> queryMakingOrderPage(MakingOrderQueryDto queryMakingOrderDto) {
        if (queryMakingOrderDto.getIndex() != null && queryMakingOrderDto.getSize() != null) {
            PageHelper.startPage(queryMakingOrderDto.getIndex(), queryMakingOrderDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产制单表列表信息
        List<MakingOrder> infoList = dao.selectList(buildQueryWrapper(queryMakingOrderDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<MakingOrder> srcPageInfo = new PageInfo<>(infoList);

        PageInfo<MakingOrderViewDto> res = MakingOrderMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
        res.getList().forEach(info -> {
            info.setSyncStatusName(info.getSyncStatus() == 0 ? "待同步" : "已同步");
        });

        return res;
    }


    /**
     * 组装查询生产制单表条件信息
     *
     * @param queryMakingOrderDto 查询生产制单表dto
     * @return 查询生产制单表条件
     */
    private QueryWrapper<MakingOrder> buildQueryWrapper(MakingOrderQueryDto queryMakingOrderDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryMakingOrderDto);
    }
}