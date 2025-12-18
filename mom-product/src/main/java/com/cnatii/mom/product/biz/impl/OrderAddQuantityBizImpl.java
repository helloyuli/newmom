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
import com.cnatii.mom.common.product.dto.add.OrderAddQuantityAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderAddQuantityModifyDto;
import com.cnatii.mom.common.product.dto.query.MarkerPropQueryDto;
import com.cnatii.mom.common.product.dto.query.OrderAddQuantityQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAddQuantityViewDto;
import com.cnatii.mom.product.biz.OrderAddQuantityBiz;
import com.cnatii.mom.product.dao.OrderAddQuantityDao;
import com.cnatii.mom.product.entity.MarkerProp;
import com.cnatii.mom.product.entity.OrderAddQuantity;
import com.cnatii.mom.product.mapper.OrderAddQuantityMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 销售订单加数表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2025-06-21
 */
@Service
public class OrderAddQuantityBizImpl extends ServiceImpl<OrderAddQuantityDao, OrderAddQuantity> implements OrderAddQuantityBiz {

    private final OrderAddQuantityDao dao;

    @Autowired(required = false)
    public OrderAddQuantityBizImpl(OrderAddQuantityDao dao) {
        this.dao = dao;
    }


    /**
     * 新增销售订单加数表信息
     *
     * @param addOrderAddQuantityDto 新增销售订单加数表信息
     * @return 新增销售订单加数表信息
     */
    @Override
    public Boolean add(OrderAddQuantityAddDto addOrderAddQuantityDto) {
        OrderAddQuantity info = OrderAddQuantityMapper.INSTANCE.addDto2Entity(addOrderAddQuantityDto);
        if (addOrderAddQuantityDto.getIsAutoFillSpecial() != null && addOrderAddQuantityDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOrderAddQuantityDto.getIsAutoFill() != null && addOrderAddQuantityDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
        info.setArticleNoSuitJoint(StringUtils.defaultString(info.getArticleNoSuitJoint()));
        info.setColour(StringUtils.defaultString(info.getColour()));
        info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增销售订单加数表信息
     *
     * @param addOrderAddQuantityDtoList 批量新增销售订单加数表信息
     * @return 批量新增销售订单加数表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<OrderAddQuantity> batchAdd(List<OrderAddQuantityAddDto> addOrderAddQuantityDtoList) {
        List<OrderAddQuantity> infoList = OrderAddQuantityMapper.INSTANCE.addDtoList2Entity(addOrderAddQuantityDtoList);
        if (addOrderAddQuantityDtoList.get(0).getIsAutoFill() != null && addOrderAddQuantityDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        if (addOrderAddQuantityDtoList.get(0).getIsAutoFillSpecial() != null && addOrderAddQuantityDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        }
        for (OrderAddQuantity info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setArticleNo(StringUtils.defaultString(info.getArticleNo()));
            info.setArticleNoSuitJoint(StringUtils.defaultString(info.getArticleNoSuitJoint()));
            info.setColour(StringUtils.defaultString(info.getColour()));
            info.setMeasures(StringUtils.defaultString(info.getMeasures()));

        }
        if (this.saveBatch(infoList)) {
            return infoList;
        }
        return null;
    }


    /**
     * 更新销售订单加数表信息
     *
     * @param modifyOrderAddQuantityDto 更新销售订单加数表信息
     * @return 更新销售订单加数表信息
     */
    @Override
    public Boolean update(OrderAddQuantityModifyDto modifyOrderAddQuantityDto) {
        OrderAddQuantity info = OrderAddQuantityMapper.INSTANCE.modifyDto2Entity(modifyOrderAddQuantityDto);
        if (modifyOrderAddQuantityDto.getIsAutoFillSpecial() != null && modifyOrderAddQuantityDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOrderAddQuantityDto.getIsAutoFill() != null && modifyOrderAddQuantityDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OrderAddQuantity> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OrderAddQuantity::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除销售订单加数表信息
     *
     * @param id 销售订单加数表Id
     * @return 删除销售订单加数表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OrderAddQuantity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderAddQuantity::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询销售订单加数表 信息
     *
     * @param queryOrderAddQuantityDto 查询销售订单加数表dto
     * @return 销售订单加数表 信息
     */
    @Override
    public OrderAddQuantity queryByModel(OrderAddQuantityQueryDto queryOrderAddQuantityDto) {
        QueryWrapper<OrderAddQuantity> queryWrapper = buildQueryWrapper(queryOrderAddQuantityDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据销售订单加数表ID查询销售订单加数表信息
     *
     * @param id 销售订单加数表ID
     * @return 根据销售订单加数表ID查询销售订单加数表信息
     */
    @Override
    public OrderAddQuantity queryById(String id) {
        QueryWrapper<OrderAddQuantity> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderAddQuantity::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询销售订单加数表列表（不分页）
     *
     * @param queryOrderAddQuantityDto 查询销售订单加数表dto
     * @return 销售订单加数表列表
     */
    @Override
    public List<OrderAddQuantity> queryList(OrderAddQuantityQueryDto queryOrderAddQuantityDto) {

        // 1、查询销售订单加数表列表信息
        return dao.selectList(buildQueryWrapper(queryOrderAddQuantityDto));
    }

    /**
     * 查询销售订单加数表列表（不分页）
     *
     * @param queryOrderAddQuantityDto 查询销售订单加数表dto
     * @return {@link List }<{@link OrderAddQuantity }>
     */
    @Override
    public List<OrderAddQuantity> queryOrderAddList(OrderAddQuantityQueryDto queryOrderAddQuantityDto) {
        QueryWrapper<OrderAddQuantity> queryWrapper = new QueryWrapper<>();
        boolean hasDevelopmentStyleNo = StrUtil.isNotBlank(queryOrderAddQuantityDto.getDevelopmentStyleNo());
        boolean hasProductionOrderId = StrUtil.isNotBlank(queryOrderAddQuantityDto.getProductionOrderId());

        if (hasDevelopmentStyleNo && hasProductionOrderId) {
            // 同时提供两个条件时，使用OR逻辑
            queryWrapper.and(wrapper -> wrapper
                    .eq("development_style_no", queryOrderAddQuantityDto.getDevelopmentStyleNo())
                    .or()
                    .eq("production_order_id", queryOrderAddQuantityDto.getProductionOrderId()));
        } else if (hasDevelopmentStyleNo) {
            queryWrapper.eq("development_style_no", queryOrderAddQuantityDto.getDevelopmentStyleNo());
        } else if (hasProductionOrderId) {
            queryWrapper.eq("production_order_id", queryOrderAddQuantityDto.getProductionOrderId());
        }

        return dao.selectList(queryWrapper);
    }

    /**
     * 分页查询销售订单加数表列表
     *
     * @param queryOrderAddQuantityDto 查询销售订单加数表dto
     * @return 销售订单加数表列表
     */
    @Override
    public PageInfo<OrderAddQuantityViewDto> queryOrderAddQuantityPage(OrderAddQuantityQueryDto queryOrderAddQuantityDto) {
        if (queryOrderAddQuantityDto.getIndex() != null && queryOrderAddQuantityDto.getSize() != null) {
            PageHelper.startPage(queryOrderAddQuantityDto.getIndex(), queryOrderAddQuantityDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询销售订单加数表列表信息
        List<OrderAddQuantity> infoList = dao.selectList(buildQueryWrapper(queryOrderAddQuantityDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OrderAddQuantity> srcPageInfo = new PageInfo<>(infoList);

        return OrderAddQuantityMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }





    /**
     * 组装查询明细条件信息
     * @param queryDto 查询明细条件信息
     * @return
     */
    private QueryWrapper<OrderAddQuantity> buildQueryWrapper(OrderAddQuantityQueryDto queryDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }


}
