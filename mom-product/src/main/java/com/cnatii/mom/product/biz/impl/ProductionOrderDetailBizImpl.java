package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ProductionOrderDetailAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderDetailModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderDetailViewDto;
import com.cnatii.mom.product.biz.ProductionOrderDetailBiz;
import com.cnatii.mom.product.dao.ProductionOrderDetailDao;
import com.cnatii.mom.product.entity.ProductionOrderDetail;
import com.cnatii.mom.product.mapper.ProductionOrderDetailMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 生产订单详情表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Service
public class ProductionOrderDetailBizImpl extends ServiceImpl<ProductionOrderDetailDao, ProductionOrderDetail> implements ProductionOrderDetailBiz {

    private final ProductionOrderDetailDao dao;

    @Autowired(required = false)
    public ProductionOrderDetailBizImpl(ProductionOrderDetailDao dao) {
        this.dao = dao;
    }


    /**
     * 新增生产订单详情表信息
     *
     * @param addProductionOrderDetailDto 新增生产订单详情表信息
     * @return 新增生产订单详情表信息
     */
    @Override
    public Boolean add(ProductionOrderDetailAddDto addProductionOrderDetailDto) {
        ProductionOrderDetail info = ProductionOrderDetailMapper.INSTANCE.addDto2Entity(addProductionOrderDetailDto);
        if (addProductionOrderDetailDto.getIsAutoFillSpecial() != null && addProductionOrderDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addProductionOrderDetailDto.getIsAutoFill() != null && addProductionOrderDetailDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增生产订单详情表信息
     *
     * @param addProductionOrderDetailDtoList 批量新增生产订单详情表信息
     * @return 批量新增生产订单详情表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProductionOrderDetailAddDto> addProductionOrderDetailDtoList) {
        List<ProductionOrderDetail> infoList = ProductionOrderDetailMapper.INSTANCE.addDtoList2Entity(addProductionOrderDetailDtoList);
        if (addProductionOrderDetailDtoList.get(0).getIsAutoFill() != null && addProductionOrderDetailDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addProductionOrderDetailDtoList.get(0).getIsAutoFillSpecial() != null && addProductionOrderDetailDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ProductionOrderDetail info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新生产订单详情表信息
     *
     * @param modifyProductionOrderDetailDto 更新生产订单详情表信息
     * @return 更新生产订单详情表信息
     */
    @Override
    public Boolean update(ProductionOrderDetailModifyDto modifyProductionOrderDetailDto) {
        ProductionOrderDetail info = ProductionOrderDetailMapper.INSTANCE.modifyDto2Entity(modifyProductionOrderDetailDto);
        if (modifyProductionOrderDetailDto.getIsAutoFillSpecial() != null && modifyProductionOrderDetailDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyProductionOrderDetailDto.getIsAutoFill() != null && modifyProductionOrderDetailDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProductionOrderDetail> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProductionOrderDetail::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除生产订单详情表信息
     *
     * @param id 生产订单详情表Id
     * @return 删除生产订单详情表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProductionOrderDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrderDetail::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询生产订单详情表 信息
     *
     * @param queryProductionOrderDetailDto 查询生产订单详情表dto
     * @return 生产订单详情表 信息
     */
    @Override
    public ProductionOrderDetail queryByModel(ProductionOrderDetailQueryDto queryProductionOrderDetailDto) {
        QueryWrapper<ProductionOrderDetail> queryWrapper = buildQueryWrapper(queryProductionOrderDetailDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据生产订单详情表ID查询生产订单详情表信息
     *
     * @param id 生产订单详情表ID
     * @return 根据生产订单详情表ID查询生产订单详情表信息
     */
    @Override
    public ProductionOrderDetail queryById(String id) {
        QueryWrapper<ProductionOrderDetail> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrderDetail::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询生产订单详情表列表（不分页）
     *
     * @param queryProductionOrderDetailDto 查询生产订单详情表dto
     * @return 生产订单详情表列表
     */
    @Override
    public List<ProductionOrderDetail> queryList(ProductionOrderDetailQueryDto queryProductionOrderDetailDto) {

        // 1、查询生产订单详情表列表信息
        return dao.selectList(buildQueryWrapper(queryProductionOrderDetailDto));
    }


    /**
     * 分页查询生产订单详情表列表
     *
     * @param queryProductionOrderDetailDto 查询生产订单详情表dto
     * @return 生产订单详情表列表
     */
    @Override
    public PageInfo<ProductionOrderDetailViewDto> queryProductionOrderDetailPage(ProductionOrderDetailQueryDto queryProductionOrderDetailDto) {
        if (queryProductionOrderDetailDto.getIndex() != null && queryProductionOrderDetailDto.getSize() != null) {
            PageHelper.startPage(queryProductionOrderDetailDto.getIndex(), queryProductionOrderDetailDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产订单详情表列表信息
        List<ProductionOrderDetail> infoList = dao.selectList(buildQueryWrapper(queryProductionOrderDetailDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProductionOrderDetail> srcPageInfo = new PageInfo<>(infoList);

        return ProductionOrderDetailMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询生产订单详情表条件信息
     *
     * @param queryProductionOrderDetailDto 查询生产订单详情表dto
     * @return 查询生产订单详情表条件
     */
    private QueryWrapper<ProductionOrderDetail> buildQueryWrapper(ProductionOrderDetailQueryDto queryProductionOrderDetailDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryProductionOrderDetailDto);
    }
}
