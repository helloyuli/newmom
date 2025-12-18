package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ProductionOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ProductionOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ProductionOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ProductionOrderViewDto;
import com.cnatii.mom.product.biz.ProductionOrderBiz;
import com.cnatii.mom.product.dao.ProductionOrderDao;
import com.cnatii.mom.product.entity.ProductionOrder;
import com.cnatii.mom.product.mapper.ProductionOrderMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 生产订单表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-06-22
 */
@Service
public class ProductionOrderBizImpl extends ServiceImpl<ProductionOrderDao, ProductionOrder> implements ProductionOrderBiz {

    @Resource
    private ProductionOrderDao dao;


    /**
     * 新增生产订单表信息
     *
     * @param addProductionOrderDto 新增生产订单表信息
     * @return 新增生产订单表信息
     */
    @Override
    public Boolean add(ProductionOrderAddDto addProductionOrderDto) {
        ProductionOrder info = ProductionOrderMapper.INSTANCE.addDto2Entity(addProductionOrderDto);
        if (addProductionOrderDto.getIsAutoFillSpecial() != null && addProductionOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addProductionOrderDto.getIsAutoFill() != null && addProductionOrderDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
        info.setModelId(StringUtils.defaultString(info.getModelId()));
        info.setModelCode(StringUtils.defaultString(info.getModelCode()));
        info.setSuit(StringUtils.defaultString(info.getSuit()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增生产订单表信息
     *
     * @param addProductionOrderDtoList 批量新增生产订单表信息
     * @return 批量新增生产订单表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ProductionOrderAddDto> addProductionOrderDtoList) {
        List<ProductionOrder> infoList = ProductionOrderMapper.INSTANCE.addDtoList2Entity(addProductionOrderDtoList);
        if (addProductionOrderDtoList.get(0).getIsAutoFill() != null && addProductionOrderDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addProductionOrderDtoList.get(0).getIsAutoFillSpecial() != null && addProductionOrderDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (ProductionOrder info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));
            info.setModelId(StringUtils.defaultString(info.getModelId()));
            info.setModelCode(StringUtils.defaultString(info.getModelCode()));
            info.setSuit(StringUtils.defaultString(info.getSuit()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新生产订单表信息
     *
     * @param modifyProductionOrderDto 更新生产订单表信息
     * @return 更新生产订单表信息
     */
    @Override
    public Boolean update(ProductionOrderModifyDto modifyProductionOrderDto) {
        ProductionOrder info = ProductionOrderMapper.INSTANCE.modifyDto2Entity(modifyProductionOrderDto);
        if (modifyProductionOrderDto.getIsAutoFillSpecial() != null && modifyProductionOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyProductionOrderDto.getIsAutoFill() != null && modifyProductionOrderDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ProductionOrder> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ProductionOrder::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除生产订单表信息
     *
     * @param id 生产订单表Id
     * @return 删除生产订单表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ProductionOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrder::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询生产订单表 信息
     *
     * @param queryProductionOrderDto 查询生产订单表dto
     * @return 生产订单表 信息
     */
    @Override
    public ProductionOrder queryByModel(ProductionOrderQueryDto queryProductionOrderDto) {
        QueryWrapper<ProductionOrder> queryWrapper = buildQueryWrapperSingle(queryProductionOrderDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据生产订单表ID查询生产订单表信息
     *
     * @param id 生产订单表ID
     * @return 根据生产订单表ID查询生产订单表信息
     */
    @Override
    public ProductionOrder queryById(String id) {
        QueryWrapper<ProductionOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ProductionOrder::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询生产订单表列表（不分页）
     *
     * @param queryProductionOrderDto 查询生产订单表dto
     * @return 生产订单表列表
     */
    @Override
    public List<ProductionOrder> queryList(ProductionOrderQueryDto queryProductionOrderDto) {

        // 1、查询生产订单表列表信息
        return dao.selectList(buildQueryWrapperSingle(queryProductionOrderDto));
    }


    /**
     * 分页查询生产订单表列表
     *
     * @param queryProductionOrderDto 查询生产订单表dto
     * @return 生产订单表列表
     */
    @Override
    public PageInfo<ProductionOrderViewDto> queryProductionOrderPage(ProductionOrderQueryDto queryProductionOrderDto) {
        if (queryProductionOrderDto.getIndex() != null && queryProductionOrderDto.getSize() != null) {
            PageHelper.startPage(queryProductionOrderDto.getIndex(), queryProductionOrderDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询生产订单表列表信息
        List<ProductionOrder> infoList = dao.queryProductionOrderList(buildQueryWrapper(queryProductionOrderDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ProductionOrder> srcPageInfo = new PageInfo<>(infoList);

        return ProductionOrderMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 组装查询生产订单表条件信息
     *
     * @param queryProductionOrderDto 查询生产订单表dto
     * @return 查询生产订单表条件
     */
    private QueryWrapper<ProductionOrder> buildQueryWrapperSingle(ProductionOrderQueryDto queryProductionOrderDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryProductionOrderDto);
    }


    /**
     * 组装查询生产订单表条件信息
     *
     * @param queryProductionOrderDto 查询生产订单表dto
     * @return 查询生产订单表条件
     */
    private QueryWrapper<ProductionOrder> buildQueryWrapper(ProductionOrderQueryDto queryProductionOrderDto) {
        QueryWrapper<ProductionOrder> queryWrapper = new QueryWrapper<>();

        queryWrapper.le("a.del_flag", 0);
        queryWrapper.eq("b.del_flag", 0);

        if (CollUtil.isNotEmpty(queryProductionOrderDto.getIdList())) {
            queryWrapper.in("a.id", queryProductionOrderDto.getIdList());
        }


        if (StrUtil.isNotBlank(queryProductionOrderDto.getTenantId())) {
            queryWrapper.eq("a.tenant_id", queryProductionOrderDto.getTenantId());
        }

        extracted(queryProductionOrderDto, queryWrapper);

        extracted1(queryProductionOrderDto, queryWrapper);

        if (StrUtil.isBlank(queryProductionOrderDto.getSortColumn())) {
            queryWrapper.orderByDesc("a.create_time");
        } else {
            List<CommonSortDto> commonSortDtoList = SortUtil.resolveSortList(queryProductionOrderDto.getSortColumn());
            if (CollUtil.isNotEmpty(commonSortDtoList)) {
                for (CommonSortDto sortDto : commonSortDtoList) {
                    queryWrapper.orderBy(Boolean.TRUE, sortDto.getAscFlag(), sortDto.getSortStr());
                }
            }
        }

        return queryWrapper;
    }

    private void extracted1(ProductionOrderQueryDto queryProductionOrderDto, QueryWrapper<ProductionOrder> queryWrapper) {
        if (queryProductionOrderDto.getOrderQuantity() != null) {
            queryWrapper.eq("a.order_quantity", queryProductionOrderDto.getOrderQuantity());
        }


        if (queryProductionOrderDto.getProductionStatus() != null) {
            queryWrapper.eq("a.production_status", queryProductionOrderDto.getProductionStatus());
        }

        if (StrUtil.isNotBlank(queryProductionOrderDto.getBrandId())) {
            queryWrapper.eq("b.brand_id", queryProductionOrderDto.getBrandId());
        }

        // 创建时间条件
        if (queryProductionOrderDto.getStartCreateTime() != null) {
            queryWrapper.ge("a.create_time", queryProductionOrderDto.getStartCreateTime());
        }
        if (queryProductionOrderDto.getEndCreateTime() != null) {
            queryWrapper.le("a.create_time", queryProductionOrderDto.getEndCreateTime());
        }
    }

    private void extracted(ProductionOrderQueryDto queryProductionOrderDto, QueryWrapper<ProductionOrder> queryWrapper) {
        if (StrUtil.isNotBlank(queryProductionOrderDto.getProductionNumber())) {
            queryWrapper.eq("a.production_number", queryProductionOrderDto.getProductionNumber());
        }
        if (CollUtil.isNotEmpty(queryProductionOrderDto.getProductionNumberList())) {
            queryWrapper.in("a.production_number", queryProductionOrderDto.getProductionNumberList());
        }

        if (StrUtil.isNotBlank(queryProductionOrderDto.getModelId())) {
            queryWrapper.eq("a.model_id", queryProductionOrderDto.getModelId());
        }


        if (StrUtil.isNotBlank(queryProductionOrderDto.getModelCode())) {
            queryWrapper.eq("a.model_code", queryProductionOrderDto.getModelCode());
        }
        if (CollUtil.isNotEmpty(queryProductionOrderDto.getModelCodeList())) {
            queryWrapper.in("a.model_code", queryProductionOrderDto.getModelCodeList());
        }
        if (StrUtil.isNotBlank(queryProductionOrderDto.getModelCodeLike())) {
            queryWrapper.like("a.model_code", queryProductionOrderDto.getModelCodeLike());
        }

        if (StrUtil.isNotBlank(queryProductionOrderDto.getLikeSuitModelCode())) {
            queryWrapper.like("a.suit_model_code", queryProductionOrderDto.getLikeSuitModelCode());
        }

        if (CollUtil.isNotEmpty(queryProductionOrderDto.getQuarterCodeList())) {
            queryWrapper.in("a.quarter_code", queryProductionOrderDto.getQuarterCodeList());
        }
        if (StrUtil.isNotBlank(queryProductionOrderDto.getQuarterCode())) {
            queryWrapper.eq("a.quarter_code", queryProductionOrderDto.getQuarterCode());
        }
        if (queryProductionOrderDto.getPreOrderQuantity() != null) {
            queryWrapper.eq("a.pre_order_quantity", queryProductionOrderDto.getPreOrderQuantity());
        }


        if (queryProductionOrderDto.getFirstOrderQuantity() != null) {
            queryWrapper.eq("a.first_order_quantity", queryProductionOrderDto.getFirstOrderQuantity());
        }


        if (queryProductionOrderDto.getFinalOrderQuantity() != null) {
            queryWrapper.eq("a.final_order_quantity", queryProductionOrderDto.getFinalOrderQuantity());
        }


        if (queryProductionOrderDto.getConfirmOrderQuantity() != null) {
            queryWrapper.eq("a.confirm_order_quantity", queryProductionOrderDto.getConfirmOrderQuantity());
        }
    }
}
