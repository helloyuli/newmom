package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderCountryModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryViewDto;
import com.cnatii.mom.product.biz.ProductionOrderCountryBiz;
import com.cnatii.mom.product.dao.ProductionOrderCountryDao;
import com.cnatii.mom.product.entity.ProductionOrderCountry;
import com.cnatii.mom.product.mapper.ProductionOrderCountryMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 生产订单关联国家 服务实现类
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Service
public class ProductionOrderCountryBizImpl extends ServiceImpl<ProductionOrderCountryDao, ProductionOrderCountry> implements ProductionOrderCountryBiz {

    private final ProductionOrderCountryDao dao;

    @Autowired(required = false)
    public ProductionOrderCountryBizImpl(ProductionOrderCountryDao dao) {
        this.dao = dao;
    }


    /**
     * 新增生产订单关联国家信息
     *
     * @param addProductionOrderCountryDto 新增生产订单关联国家信息
     * @return 新增生产订单关联国家信息
     */
    @Override
    public Boolean add(ProductionOrderCountryAddDto addProductionOrderCountryDto) {
        ProductionOrderCountry info = ProductionOrderCountryMapper.INSTANCE.addDto2Entity(addProductionOrderCountryDto);
        if (addProductionOrderCountryDto.getIsAutoFillSpecial() != null && addProductionOrderCountryDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSuitModelCode(StringUtils.defaultString(info.getSuitModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setSuit(StringUtils.defaultString(info.getSuit()));
        info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
        info.setCountryName(StringUtils.defaultString(info.getCountryName()));
        info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
        info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
        info.setOrderUnique(StringUtils.defaultString(info.getOrderUnique()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增生产订单关联国家信息
     *
     * @param addProductionOrderCountryDtoList 批量新增生产订单关联国家信息
     * @return 批量新增生产订单关联国家信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProductionOrderCountryAddDto> addProductionOrderCountryDtoList) {
        List<ProductionOrderCountry> infoList = batchProductionOrderCountryHandel(addProductionOrderCountryDtoList);
        return this.saveBatch(infoList);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<ProductionOrderCountry> batchAddList(List<ProductionOrderCountryAddDto> addProductionOrderCountryDtoList) {
        List<ProductionOrderCountry> infoList = batchProductionOrderCountryHandel(addProductionOrderCountryDtoList);
        boolean flag = this.saveBatch(infoList);
        if (!flag) {
            return null;
        }
        return infoList;
    }


    private List<ProductionOrderCountry> batchProductionOrderCountryHandel(List<ProductionOrderCountryAddDto> addProductionOrderCountryDtoList) {
        List<ProductionOrderCountry> infoList = ProductionOrderCountryMapper.INSTANCE.addDtoList2Entity(addProductionOrderCountryDtoList);
        if (addProductionOrderCountryDtoList.get(0).getIsAutoFillSpecial() != null && addProductionOrderCountryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ProductionOrderCountry info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSuitModelCode(StringUtils.defaultString(info.getSuitModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setSuit(StringUtils.defaultString(info.getSuit()));
            info.setCountryCode(StringUtils.defaultString(info.getCountryCode()));
            info.setCountryName(StringUtils.defaultString(info.getCountryName()));
            info.setQuarterCode(StringUtils.defaultString(info.getQuarterCode()));
            info.setQuarterName(StringUtils.defaultString(info.getQuarterName()));
            info.setOrderUnique(StringUtils.defaultString(info.getOrderUnique()));
            info.setVbeln(StringUtils.defaultString(info.getVbeln()));
            info.setPosnr(StringUtils.defaultString(info.getPosnr()));

        }
        return infoList;
    }

    /**
     * 更新生产订单关联国家信息
     *
     * @param modifyProductionOrderCountryDto 更新生产订单关联国家信息
     * @return 更新生产订单关联国家信息
     */
    @Override
    public Boolean update(ProductionOrderCountryModifyDto modifyProductionOrderCountryDto) {
        ProductionOrderCountry info = ProductionOrderCountryMapper.INSTANCE.modifyDto2Entity(modifyProductionOrderCountryDto);
        if (modifyProductionOrderCountryDto.getIsAutoFillSpecial() != null && modifyProductionOrderCountryDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProductionOrderCountry> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProductionOrderCountry::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除生产订单关联国家信息
     *
     * @param id 生产订单关联国家Id
     * @return 删除生产订单关联国家信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProductionOrderCountry> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrderCountry::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询生产订单关联国家 信息
     *
     * @param queryProductionOrderCountryDto 查询生产订单关联国家dto
     * @return 生产订单关联国家 信息
     */
    @Override
    public ProductionOrderCountry queryByModel(ProductionOrderCountryQueryDto queryProductionOrderCountryDto) {
        QueryWrapper<ProductionOrderCountry> queryWrapper = buildQueryWrapper(queryProductionOrderCountryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据生产订单关联国家ID查询生产订单关联国家信息
     *
     * @param id 生产订单关联国家ID
     * @return 根据生产订单关联国家ID查询生产订单关联国家信息
     */
    @Override
    public ProductionOrderCountry queryById(String id) {
        QueryWrapper<ProductionOrderCountry> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrderCountry::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询生产订单关联国家列表（不分页）
     *
     * @param queryProductionOrderCountryDto 查询生产订单关联国家dto
     * @return 生产订单关联国家列表
     */
    @Override
    public List<ProductionOrderCountry> queryList(ProductionOrderCountryQueryDto queryProductionOrderCountryDto) {

        // 1、查询生产订单关联国家列表信息
        return dao.selectList(buildQueryWrapper(queryProductionOrderCountryDto));
    }


    /**
     * 分页查询生产订单关联国家列表
     *
     * @param queryProductionOrderCountryDto 查询生产订单关联国家dto
     * @return 生产订单关联国家列表
     */
    @Override
    public PageInfo<ProductionOrderCountryViewDto> queryProductionOrderCountryPage(ProductionOrderCountryQueryDto queryProductionOrderCountryDto) {
        if (queryProductionOrderCountryDto.getIndex() != null && queryProductionOrderCountryDto.getSize() != null) {
            PageHelper.startPage(queryProductionOrderCountryDto.getIndex(), queryProductionOrderCountryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产订单关联国家列表信息
        List<ProductionOrderCountry> infoList = dao.selectList(buildQueryWrapper(queryProductionOrderCountryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProductionOrderCountry> srcPageInfo = new PageInfo<>(infoList);

        return ProductionOrderCountryMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询生产订单关联国家条件信息
     *
     * @param queryProductionOrderCountryDto 查询生产订单关联国家dto
     * @return 查询生产订单关联国家条件
     */
    private QueryWrapper<ProductionOrderCountry> buildQueryWrapper(ProductionOrderCountryQueryDto queryProductionOrderCountryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProductionOrderCountryDto);
    }
}
