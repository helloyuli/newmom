package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.OrderAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.product.biz.OrderBiz;
import com.cnatii.mom.product.dao.OrderDao;
import com.cnatii.mom.product.entity.Order;
import com.cnatii.mom.product.mapper.OrderMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 销售订单表 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Service
public class OrderBizImpl extends ServiceImpl<OrderDao, Order> implements OrderBiz {

    private final OrderDao dao;

    @Autowired(required = false)
    public OrderBizImpl(OrderDao dao) {
        this.dao = dao;
    }


    /**
     * 新增销售订单表信息
     *
     * @param addOrderDto 新增销售订单表信息
     * @return 新增销售订单表信息
     */
    @Override
    public String add(OrderAddDto addOrderDto) {
        Order info = OrderMapper.INSTANCE.addDto2Entity(addOrderDto);

        info.setId(StringUtils.defaultString(info.getId()));

        info.setOrderNumber(StringUtils.defaultString(info.getOrderNumber()));
        info.setSourceNumber(StringUtils.defaultString(info.getSourceNumber()));
        info.setStyleId(StringUtils.defaultString(info.getStyleId()));
        info.setOrderAttribute(StringUtils.defaultString(info.getOrderAttribute()));
        info.setSaleType(StringUtils.defaultString(info.getSaleType()));
        info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
        info.setServiceCustomerId(StringUtils.defaultString(info.getServiceCustomerId()));
        info.setCustomerExample(StringUtils.defaultString(info.getCustomerExample()));
        info.setOrderUnit(StringUtils.defaultString(info.getOrderUnit()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));


        if (dao.insert(info) > 0) {
            return info.getId();
        }
        return null;
    }


    /**
     * 批量新增销售订单表信息
     *
     * @param addOrderDtoList 批量新增销售订单表信息
     * @return 批量新增销售订单表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<Order> batchAdd(List<OrderAddDto> addOrderDtoList) {
        List<Order> infoList = OrderMapper.INSTANCE.addDtoList2Entity(addOrderDtoList);
        for (Order info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setOrderNumber(StringUtils.defaultString(info.getOrderNumber()));
            info.setSourceNumber(StringUtils.defaultString(info.getSourceNumber()));
            info.setStyleId(StringUtils.defaultString(info.getStyleId()));
            info.setOrderAttribute(StringUtils.defaultString(info.getOrderAttribute()));
            info.setSaleType(StringUtils.defaultString(info.getSaleType()));
            info.setWarehouseId(StringUtils.defaultString(info.getWarehouseId()));
            info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
            info.setServiceCustomerId(StringUtils.defaultString(info.getServiceCustomerId()));
            info.setCustomerExample(StringUtils.defaultString(info.getCustomerExample()));
            info.setOrderUnit(StringUtils.defaultString(info.getOrderUnit()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
        }
        VOUtil.fillCreateList(infoList);
        if (saveBatch(infoList)) {
            return infoList;
        }
        return null;
    }


    /**
     * 更新销售订单表信息
     *
     * @param modifyOrderDto 更新销售订单表信息
     * @return 更新销售订单表信息
     */
    @Override
    public Boolean update(OrderModifyDto modifyOrderDto) {
        Order info = OrderMapper.INSTANCE.modifyDto2Entity(modifyOrderDto);

        UpdateWrapper<Order> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(Order::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除销售订单表信息
     *
     * @param id 销售订单表Id
     * @return 删除销售订单表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Order::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询销售订单表 信息
     *
     * @param queryOrderDto 查询销售订单表dto
     * @return 销售订单表 信息
     */
    @Override
    public Order queryByModel(OrderQueryDto queryOrderDto) {
        QueryWrapper<Order> queryWrapper = buildQueryWrapper(queryOrderDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据销售订单表ID查询销售订单表信息
     *
     * @param id 销售订单表ID
     * @return 根据销售订单表ID查询销售订单表信息
     */
    @Override
    public Order queryById(String id) {
        QueryWrapper<Order> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(Order::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询销售订单表列表（不分页）
     *
     * @param queryOrderDto 查询销售订单表dto
     * @return 销售订单表列表
     */
    @Override
    public List<Order> queryList(OrderQueryDto queryOrderDto) {

        // 1、查询销售订单表列表信息
        return dao.selectList(buildQueryWrapper(queryOrderDto));
    }


    /**
     * 分页查询销售订单表列表
     *
     * @param queryOrderDto 查询销售订单表dto
     * @return 销售订单表列表
     */
    @Override
    public PageInfo<OrderViewDto> queryOrderPage(OrderQueryDto queryOrderDto) {
        if (queryOrderDto.getIndex() != null && queryOrderDto.getSize() != null) {
            PageHelper.startPage(queryOrderDto.getIndex(), queryOrderDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询销售订单表列表信息
        List<Order> infoList = dao.selectList(buildQueryWrapper(queryOrderDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<Order> srcPageInfo = new PageInfo<>(infoList);

        return OrderMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询销售订单表条件信息
     *
     * @param queryOrderDto 查询销售订单表dto
     * @return 查询销售订单表条件
     */
    private QueryWrapper<Order> buildQueryWrapper(OrderQueryDto queryOrderDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryOrderDto);
    }
    
    @Override
    public Long countModel(OrderQueryDto queryDto) {
        return dao.countModels(queryDto);
    }
    
    @Override
    public Long countOrder(OrderQueryDto queryDto) {
        return dao.countOrders(queryDto);
    }
    
    @Override
    public Long countSku(OrderQueryDto queryDto) {
        return dao.countSkus(queryDto);
    }
}
