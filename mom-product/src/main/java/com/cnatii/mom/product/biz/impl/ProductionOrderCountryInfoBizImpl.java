package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryInfoAddDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryInfoQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderCountryInfoViewDto;
import com.cnatii.mom.product.biz.ProductionOrderCountryInfoBiz;
import com.cnatii.mom.product.dao.ProductionOrderCountryInfoDao;
import com.cnatii.mom.product.entity.ProductionOrderCountryInfo;
import com.cnatii.mom.product.mapper.ProductionOrderCountryInfoMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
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
public class ProductionOrderCountryInfoBizImpl extends ServiceImpl<ProductionOrderCountryInfoDao, ProductionOrderCountryInfo> implements ProductionOrderCountryInfoBiz {

    @Resource
    private ProductionOrderCountryInfoDao dao;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<ProductionOrderCountryInfo> saveOrUpdateBatchList(List<ProductionOrderCountryInfoAddDto> addDtoList) {
        if (CollUtil.isEmpty(addDtoList)) {
            return List.of();
        }

        // 将DTO转换为实体
        List<ProductionOrderCountryInfo> entityList = ProductionOrderCountryInfoMapper.INSTANCE.addDtoList2Entity(addDtoList);
        
        // 根据项目规范进行自动填充
        if (addDtoList.get(0).getIsAutoFill() != null && addDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(entityList);
        }
        if (addDtoList.get(0).getIsAutoFillSpecial() != null && addDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(entityList);
        }
        
        // 初始化默认值，避免有些字段为null
        for (ProductionOrderCountryInfo entity : entityList) {
            entity.setId(StringUtils.defaultString(entity.getId()));
            entity.setModelId(StringUtils.defaultString(entity.getModelId()));
            entity.setModelCode(StringUtils.defaultString(entity.getModelCode()));
            entity.setSuitModelCode(StringUtils.defaultString(entity.getSuitModelCode()));
            entity.setSuit(StringUtils.defaultString(entity.getSuit()));
            entity.setCountryCode(StringUtils.defaultString(entity.getCountryCode()));
            entity.setCountryName(StringUtils.defaultString(entity.getCountryName()));
            entity.setQuarterCode(StringUtils.defaultString(entity.getQuarterCode()));
            entity.setQuarterName(StringUtils.defaultString(entity.getQuarterName()));
        }

        // 批量保存
        this.saveOrUpdateBatch(entityList);

        // 返回已保存的实体列表
        return entityList;
    }

    @Override
    public PageInfo<ProductionOrderCountryInfoViewDto> queryProductionOrderCountryInfoPage(ProductionOrderCountryInfoQueryDto queryProductionOrderCountryDto) {
        if (queryProductionOrderCountryDto.getIndex() != null && queryProductionOrderCountryDto.getSize() != null) {
            PageHelper.startPage(queryProductionOrderCountryDto.getIndex(), queryProductionOrderCountryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产订单关联国家列表信息
        List<ProductionOrderCountryInfo> infoList = dao.selectList(QueryWrapperUtil.buildQueryWrapper(queryProductionOrderCountryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProductionOrderCountryInfo> srcPageInfo = new PageInfo<>(infoList);

        return ProductionOrderCountryInfoMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    @Override
    public ProductionOrderCountryInfo queryById(String id) {
        QueryWrapper<ProductionOrderCountryInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrderCountryInfo::getId, id);
        return dao.selectOne(queryWrapper);
    }

    @Override
    public ProductionOrderCountryInfo queryByModel(ProductionOrderCountryInfoQueryDto queryDto) {
        QueryWrapper<ProductionOrderCountryInfo> queryWrapper = buildQueryWrapper(queryDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    @Override
    public List<ProductionOrderCountryInfo> queryList(ProductionOrderCountryInfoQueryDto queryDto) {
        return dao.selectList(buildQueryWrapper(queryDto));
    }

    private QueryWrapper<ProductionOrderCountryInfo> buildQueryWrapper(ProductionOrderCountryInfoQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }
}
