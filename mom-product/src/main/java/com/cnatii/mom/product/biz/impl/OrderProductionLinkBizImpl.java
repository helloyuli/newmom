package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.entity.dto.CommonSortDto;
import com.cnatii.mom.common.entity.util.SortUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.OrderProductionLinkAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderProductionLinkModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderProductionLinkQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderProductionLinkViewDto;
import com.cnatii.mom.product.biz.OrderProductionLinkBiz;
import com.cnatii.mom.product.dao.OrderProductionLinkDao;
import com.cnatii.mom.product.entity.OrderProductionLink;
import com.cnatii.mom.product.mapper.OrderProductionLinkMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import cn.hutool.core.collection.CollUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 销售订单关联生产订单表 服务实现类
 * </p>
 *
 * @author zyj
 * @since 2025-08-13
 */
@Service
public class OrderProductionLinkBizImpl extends ServiceImpl<OrderProductionLinkDao, OrderProductionLink> implements OrderProductionLinkBiz {

    private final OrderProductionLinkDao dao;

    @Autowired(required = false)
    public OrderProductionLinkBizImpl(OrderProductionLinkDao dao) {
        this.dao = dao;
    }


    /**
     * 新增销售订单关联生产订单表信息
     *
     * @param addOrderProductionLinkDto 新增销售订单关联生产订单表信息
     * @return 新增销售订单关联生产订单表信息
     */
    @Override
    public Boolean add(OrderProductionLinkAddDto addOrderProductionLinkDto) {
        OrderProductionLink info = OrderProductionLinkMapper.INSTANCE.addDto2Entity(addOrderProductionLinkDto);
        if (addOrderProductionLinkDto.getIsAutoFillSpecial() != null && addOrderProductionLinkDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        } else {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setOrderId(StringUtils.defaultString(info.getOrderId()));
        info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
        info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增销售订单关联生产订单表信息
     *
     * @param addOrderProductionLinkDtoList 批量新增销售订单关联生产订单表信息
     * @return 批量新增销售订单关联生产订单表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OrderProductionLinkAddDto> addOrderProductionLinkDtoList) {
        List<OrderProductionLink> infoList = OrderProductionLinkMapper.INSTANCE.addDtoList2Entity(addOrderProductionLinkDtoList);
        if (addOrderProductionLinkDtoList.get(0).getIsAutoFillSpecial() != null && addOrderProductionLinkDtoList.get(0).getIsAutoFillSpecial()) {
            VOUtil.fillCreateListSpecial(infoList);
        } else {
            VOUtil.fillCreateList(infoList);
        }
        for (OrderProductionLink info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setOrderId(StringUtils.defaultString(info.getOrderId()));
            info.setProductionOrderId(StringUtils.defaultString(info.getProductionOrderId()));
            info.setProductionNumber(StringUtils.defaultString(info.getProductionNumber()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新销售订单关联生产订单表信息
     *
     * @param modifyOrderProductionLinkDto 更新销售订单关联生产订单表信息
     * @return 更新销售订单关联生产订单表信息
     */
    @Override
    public Boolean update(OrderProductionLinkModifyDto modifyOrderProductionLinkDto) {
        OrderProductionLink info = OrderProductionLinkMapper.INSTANCE.modifyDto2Entity(modifyOrderProductionLinkDto);
        if (modifyOrderProductionLinkDto.getIsAutoFillSpecial() != null && modifyOrderProductionLinkDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        } else {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OrderProductionLink> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OrderProductionLink::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除销售订单关联生产订单表信息
     *
     * @param id 销售订单关联生产订单表Id
     * @return 删除销售订单关联生产订单表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OrderProductionLink> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderProductionLink::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询销售订单关联生产订单表 信息
     *
     * @param queryOrderProductionLinkDto 查询销售订单关联生产订单表dto
     * @return 销售订单关联生产订单表 信息
     */
    @Override
    public OrderProductionLink queryByModel(OrderProductionLinkQueryDto queryOrderProductionLinkDto) {
        QueryWrapper<OrderProductionLink> queryWrapper = buildQueryWrapper(queryOrderProductionLinkDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据销售订单关联生产订单表ID查询销售订单关联生产订单表信息
     *
     * @param id 销售订单关联生产订单表ID
     * @return 根据销售订单关联生产订单表ID查询销售订单关联生产订单表信息
     */
    @Override
    public OrderProductionLink queryById(String id) {
        QueryWrapper<OrderProductionLink> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderProductionLink::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询销售订单关联生产订单表列表（不分页）
     *
     * @param queryOrderProductionLinkDto 查询销售订单关联生产订单表dto
     * @return 销售订单关联生产订单表列表
     */
    @Override
    public List<OrderProductionLink> queryList(OrderProductionLinkQueryDto queryOrderProductionLinkDto) {

        // 1、查询销售订单关联生产订单表列表信息
        return dao.selectList(buildQueryWrapper(queryOrderProductionLinkDto));
    }


    /**
     * 分页查询销售订单关联生产订单表列表
     *
     * @param queryOrderProductionLinkDto 查询销售订单关联生产订单表dto
     * @return 销售订单关联生产订单表列表
     */
    @Override
    public PageInfo<OrderProductionLinkViewDto> queryOrderProductionLinkPage(OrderProductionLinkQueryDto queryOrderProductionLinkDto) {
        if (queryOrderProductionLinkDto.getIndex() != null && queryOrderProductionLinkDto.getSize() != null) {
            PageHelper.startPage(queryOrderProductionLinkDto.getIndex(), queryOrderProductionLinkDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询销售订单关联生产订单表列表信息
        List<OrderProductionLink> infoList = dao.selectList(buildQueryWrapper(queryOrderProductionLinkDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OrderProductionLink> srcPageInfo = new PageInfo<>(infoList);

        return OrderProductionLinkMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询销售订单关联生产订单表条件信息
     *
     * @param queryOrderProductionLinkDto 查询销售订单关联生产订单表dto
     * @return 查询销售订单关联生产订单表条件
     */
    private QueryWrapper<OrderProductionLink> buildQueryWrapper(OrderProductionLinkQueryDto queryOrderProductionLinkDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryOrderProductionLinkDto);
    }
}
