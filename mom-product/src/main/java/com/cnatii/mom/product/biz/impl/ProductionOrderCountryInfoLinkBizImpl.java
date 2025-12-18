package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ProductionOrderCountryInfoLinkAddDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountryInfoLinkQueryDto;
import com.cnatii.mom.product.biz.ProductionOrderCountryInfoLinkBiz;
import com.cnatii.mom.product.dao.ProductionOrderCountryInfoLinkDao;
import com.cnatii.mom.product.entity.ProductionOrderCountryInfoLink;
import com.cnatii.mom.product.mapper.ProductionOrderCountryInfoLinkMapper;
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
public class ProductionOrderCountryInfoLinkBizImpl extends ServiceImpl<ProductionOrderCountryInfoLinkDao, ProductionOrderCountryInfoLink> implements ProductionOrderCountryInfoLinkBiz {

    @Resource
    private ProductionOrderCountryInfoLinkDao dao;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void batchAdd(List<ProductionOrderCountryInfoLinkAddDto> addDtoList) {
        if (CollUtil.isEmpty(addDtoList)) {
            return;
        }

        // 将DTO转换为实体
        List<ProductionOrderCountryInfoLink> entityList = ProductionOrderCountryInfoLinkMapper.INSTANCE.addDtoList2Entity(addDtoList);
        
        // 根据项目规范进行自动填充
        if (addDtoList.get(0).getIsAutoFill() != null && addDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(entityList);
        }
        if (addDtoList.get(0).getIsAutoFillSpecial() != null && addDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(entityList);
        }
        
        // 初始化默认值，避免有些字段为null
        for (ProductionOrderCountryInfoLink entity : entityList) {
            entity.setId(StringUtils.defaultString(entity.getId()));
            entity.setProductionOrderCountryInfoId(StringUtils.defaultString(entity.getProductionOrderCountryInfoId()));
            entity.setProductionOrderCountryId(StringUtils.defaultString(entity.getProductionOrderCountryId()));
        }

        // 批量保存
        this.saveBatch(entityList);
    }

    @Override
    public List<ProductionOrderCountryInfoLink> queryList(ProductionOrderCountryInfoLinkQueryDto queryProductionOrderCountryDto) {

        // 1、查询生产订单关联国家列表信息
        return dao.selectList(buildQueryWrapper(queryProductionOrderCountryDto));
    }

    private QueryWrapper<ProductionOrderCountryInfoLink> buildQueryWrapper(ProductionOrderCountryInfoLinkQueryDto queryProductionOrderCountryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProductionOrderCountryDto);
    }
}
