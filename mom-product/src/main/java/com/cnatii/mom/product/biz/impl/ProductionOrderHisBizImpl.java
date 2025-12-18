package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ProductionOrderHisAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderHisModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderHisQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderHisViewDto;
import com.cnatii.mom.product.biz.ProductionOrderHisBiz;
import com.cnatii.mom.product.dao.ProductionOrderHisDao;
import com.cnatii.mom.product.entity.ProductionOrderHis;
import com.cnatii.mom.product.mapper.ProductionOrderHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 生产订单变更记录 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-07-18
 */
@Service
public class ProductionOrderHisBizImpl extends ServiceImpl<ProductionOrderHisDao, ProductionOrderHis> implements ProductionOrderHisBiz {

    private final ProductionOrderHisDao dao;

    @Autowired(required = false)
    public ProductionOrderHisBizImpl(ProductionOrderHisDao dao) {
        this.dao = dao;
    }


    /**
     * 新增生产订单变更记录信息
     *
     * @param addProductionOrderHisDto 新增生产订单变更记录信息
     * @return 新增生产订单变更记录信息
     */
    @Override
    public Boolean add(ProductionOrderHisAddDto addProductionOrderHisDto) {
        ProductionOrderHis info = ProductionOrderHisMapper.INSTANCE.addDto2Entity(addProductionOrderHisDto);
        if (addProductionOrderHisDto.getIsAutoFillSpecial() != null && addProductionOrderHisDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionOrdderId(StringUtils.defaultString(info.getProductionOrdderId()));
        info.setChangeDate(StringUtils.defaultString(info.getChangeDate()));
        info.setLastOrderBatch(StringUtils.defaultString(info.getLastOrderBatch()));
        info.setLastOrderBatchName(StringUtils.defaultString(info.getLastOrderBatchName()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setDeliveryDate(StringUtils.defaultString(info.getDeliveryDate()));
        info.setSizeDetail(StringUtils.defaultString(info.getSizeDetail()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增生产订单变更记录信息
     *
     * @param addProductionOrderHisDtoList 批量新增生产订单变更记录信息
     * @return 批量新增生产订单变更记录信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProductionOrderHisAddDto> addProductionOrderHisDtoList) {
        List<ProductionOrderHis> infoList = ProductionOrderHisMapper.INSTANCE.addDtoList2Entity(addProductionOrderHisDtoList);
        if (addProductionOrderHisDtoList.get(0).getIsAutoFillSpecial() != null && addProductionOrderHisDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ProductionOrderHis info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionOrdderId(StringUtils.defaultString(info.getProductionOrdderId()));
            info.setChangeDate(StringUtils.defaultString(info.getChangeDate()));
            info.setLastOrderBatch(StringUtils.defaultString(info.getLastOrderBatch()));
            info.setLastOrderBatchName(StringUtils.defaultString(info.getLastOrderBatchName()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setDeliveryDate(StringUtils.defaultString(info.getDeliveryDate()));
            info.setSizeDetail(StringUtils.defaultString(info.getSizeDetail()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新生产订单变更记录信息
     *
     * @param modifyProductionOrderHisDto 更新生产订单变更记录信息
     * @return 更新生产订单变更记录信息
     */
    @Override
    public Boolean update(ProductionOrderHisModifyDto modifyProductionOrderHisDto) {
        ProductionOrderHis info = ProductionOrderHisMapper.INSTANCE.modifyDto2Entity(modifyProductionOrderHisDto);
        if (modifyProductionOrderHisDto.getIsAutoFillSpecial() != null && modifyProductionOrderHisDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProductionOrderHis> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProductionOrderHis::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除生产订单变更记录信息
     *
     * @param id 生产订单变更记录Id
     * @return 删除生产订单变更记录信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProductionOrderHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrderHis::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询生产订单变更记录 信息
     *
     * @param queryProductionOrderHisDto 查询生产订单变更记录dto
     * @return 生产订单变更记录 信息
     */
    @Override
    public ProductionOrderHis queryByModel(ProductionOrderHisQueryDto queryProductionOrderHisDto) {
        QueryWrapper<ProductionOrderHis> queryWrapper = buildQueryWrapper(queryProductionOrderHisDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据生产订单变更记录ID查询生产订单变更记录信息
     *
     * @param id 生产订单变更记录ID
     * @return 根据生产订单变更记录ID查询生产订单变更记录信息
     */
    @Override
    public ProductionOrderHis queryById(String id) {
        QueryWrapper<ProductionOrderHis> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrderHis::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询生产订单变更记录列表（不分页）
     *
     * @param queryProductionOrderHisDto 查询生产订单变更记录dto
     * @return 生产订单变更记录列表
     */
    @Override
    public List<ProductionOrderHis> queryList(ProductionOrderHisQueryDto queryProductionOrderHisDto) {

        queryProductionOrderHisDto.setSortColumn("-createTime,+articleNo");
        QueryWrapper<ProductionOrderHis> queryWrapper = buildQueryWrapper(queryProductionOrderHisDto);
        // 1、查询生产订单变更记录列表信息
        return dao.selectList(queryWrapper);
    }


    /**
     * 分页查询生产订单变更记录列表
     *
     * @param queryProductionOrderHisDto 查询生产订单变更记录dto
     * @return 生产订单变更记录列表
     */
    @Override
    public PageInfo<ProductionOrderHisViewDto> queryProductionOrderHisPage(ProductionOrderHisQueryDto queryProductionOrderHisDto) {
        if (queryProductionOrderHisDto.getIndex() != null && queryProductionOrderHisDto.getSize() != null) {
            PageHelper.startPage(queryProductionOrderHisDto.getIndex(), queryProductionOrderHisDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产订单变更记录列表信息
        List<ProductionOrderHis> infoList = dao.selectList(buildQueryWrapper(queryProductionOrderHisDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProductionOrderHis> srcPageInfo = new PageInfo<>(infoList);

        return ProductionOrderHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询生产订单变更记录条件信息
     *
     * @param queryProductionOrderHisDto 查询生产订单变更记录dto
     * @return 查询生产订单变更记录条件
     */
    private QueryWrapper<ProductionOrderHis> buildQueryWrapper(ProductionOrderHisQueryDto queryProductionOrderHisDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProductionOrderHisDto);
    }
}