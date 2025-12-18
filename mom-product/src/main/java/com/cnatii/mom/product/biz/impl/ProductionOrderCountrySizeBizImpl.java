package com.cnatii.mom.product.biz.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ProductionOrderCountrySizeAddDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderCountrySizeQueryDto;
import com.cnatii.mom.product.biz.ProductionOrderCountrySizeBiz;
import com.cnatii.mom.product.dao.ProductionOrderCountrySizeDao;
import com.cnatii.mom.product.entity.ProductionOrderCountrySize;
import com.cnatii.mom.product.mapper.ProductionOrderCountrySizeMapper;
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
public class ProductionOrderCountrySizeBizImpl extends ServiceImpl<ProductionOrderCountrySizeDao, ProductionOrderCountrySize> implements ProductionOrderCountrySizeBiz {

    private final ProductionOrderCountrySizeDao dao;

    @Autowired(required = false)
    public ProductionOrderCountrySizeBizImpl(ProductionOrderCountrySizeDao dao) {
        this.dao = dao;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean batchAdd(List<ProductionOrderCountrySizeAddDto> addProductionOrderCountryDtoList) {
        List<ProductionOrderCountrySize> infoList = ProductionOrderCountrySizeMapper.INSTANCE.addDtoList2Entity(addProductionOrderCountryDtoList);
        if (addProductionOrderCountryDtoList.get(0).getIsAutoFillSpecial() != null && addProductionOrderCountryDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (ProductionOrderCountrySize info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));

        }
        return this.saveBatch(infoList);
    }

    @Override
    public List<ProductionOrderCountrySize> queryList(ProductionOrderCountrySizeQueryDto queryProductionOrderCountryDto) {

        return dao.selectList(buildQueryWrapper(queryProductionOrderCountryDto));
    }


    /**
     * 构建查询条件
     */
    private QueryWrapper<ProductionOrderCountrySize> buildQueryWrapper(ProductionOrderCountrySizeQueryDto queryProductionOrderCountrySizeDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProductionOrderCountrySizeDto);
    }
}
