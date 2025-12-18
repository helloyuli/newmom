package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.ShippingOrderAddDto;
import com.cnatii.mom.common.product.dto.modify.ShippingOrderModifyDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.cnatii.mom.product.biz.ShippingOrderBiz;
import com.cnatii.mom.product.dao.ShippingOrderDao;
import com.cnatii.mom.product.entity.ShippingOrder;
import com.cnatii.mom.product.mapper.ShippingOrderMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 发货单主表 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@Service
public class ShippingOrderBizImpl extends ServiceImpl<ShippingOrderDao, ShippingOrder> implements ShippingOrderBiz {

    private final ShippingOrderDao dao;

    @Autowired(required = false)
    public ShippingOrderBizImpl(ShippingOrderDao dao) {
        this.dao = dao;
    }


    /**
     * 新增发货单主表信息
     *
     * @param addShippingOrderDto 新增发货单主表信息
     * @return 新增发货单主表信息
     */
    @Override
    public Boolean add(ShippingOrderAddDto addShippingOrderDto) {
        ShippingOrder info = ShippingOrderMapper.INSTANCE.addDto2Entity(addShippingOrderDto);
        if (addShippingOrderDto.getIsAutoFillSpecial() != null && addShippingOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addShippingOrderDto.getIsAutoFill() != null && addShippingOrderDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setShippingOrderNumber(StringUtils.defaultString(info.getShippingOrderNumber()));
        info.setCustomer(StringUtils.defaultString(info.getCustomer()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增发货单主表信息
     *
     * @param addShippingOrderDtoList 批量新增发货单主表信息
     * @return 批量新增发货单主表信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<ShippingOrderAddDto> addShippingOrderDtoList) {
        List<ShippingOrder> infoList = ShippingOrderMapper.INSTANCE.addDtoList2Entity(addShippingOrderDtoList);
        if (addShippingOrderDtoList.get(0).getIsAutoFill() != null && addShippingOrderDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (ShippingOrder info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setShippingOrderNumber(StringUtils.defaultString(info.getShippingOrderNumber()));
            info.setCustomer(StringUtils.defaultString(info.getCustomer()));
            info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新发货单主表信息
     *
     * @param modifyShippingOrderDto 更新发货单主表信息
     * @return 更新发货单主表信息
     */
    @Override
    public Boolean update(ShippingOrderModifyDto modifyShippingOrderDto) {
        ShippingOrder info = ShippingOrderMapper.INSTANCE.modifyDto2Entity(modifyShippingOrderDto);
        if (modifyShippingOrderDto.getIsAutoFillSpecial() != null && modifyShippingOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyShippingOrderDto.getIsAutoFill() != null && modifyShippingOrderDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<ShippingOrder> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(ShippingOrder::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除发货单主表信息
     *
     * @param id 发货单主表Id
     * @return 删除发货单主表信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<ShippingOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ShippingOrder::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询发货单主表 信息
     *
     * @param queryShippingOrderDto 查询发货单主表dto
     * @return 发货单主表 信息
     */
    @Override
    public ShippingOrder queryByModel(ShippingOrderQueryDto queryShippingOrderDto) {
        QueryWrapper<ShippingOrder> queryWrapper = buildQueryWrapper(queryShippingOrderDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据发货单主表ID查询发货单主表信息
     *
     * @param id 发货单主表ID
     * @return 根据发货单主表ID查询发货单主表信息
     */
    @Override
    public ShippingOrder queryById(String id) {
        QueryWrapper<ShippingOrder> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(ShippingOrder::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询发货单主表列表（不分页）
     *
     * @param queryShippingOrderDto 查询发货单主表dto
     * @return 发货单主表列表
     */
    @Override
    public List<ShippingOrder> queryList(ShippingOrderQueryDto queryShippingOrderDto) {

        // 1、查询发货单主表列表信息
        return dao.selectList(buildQueryWrapper(queryShippingOrderDto));
    }


    /**
     * 分页查询发货单主表列表
     *
     * @param queryShippingOrderDto 查询发货单主表dto
     * @return 发货单主表列表
     */
    @Override
    public PageInfo<ShippingOrderViewDto> queryShippingOrderPage(ShippingOrderQueryDto queryShippingOrderDto) {
        if (queryShippingOrderDto.getIndex() != null && queryShippingOrderDto.getSize() != null) {
            PageHelper.startPage(queryShippingOrderDto.getIndex(), queryShippingOrderDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询发货单主表列表信息
        List<ShippingOrder> infoList = dao.selectList(buildQueryWrapper(queryShippingOrderDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<ShippingOrder> srcPageInfo = new PageInfo<>(infoList);

        return ShippingOrderMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 新增发货单主表信息
     * @param addShippingOrderDto
     * @return
     */
    @Override
    public String addShippingOrderId(ShippingOrderAddDto addShippingOrderDto) {
        ShippingOrder info = ShippingOrderMapper.INSTANCE.addDto2Entity(addShippingOrderDto);
        if (addShippingOrderDto.getIsAutoFillSpecial() != null && addShippingOrderDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addShippingOrderDto.getIsAutoFill() != null && addShippingOrderDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setShippingOrderNumber(StringUtils.defaultString(info.getShippingOrderNumber()));
        info.setCustomer(StringUtils.defaultString(info.getCustomer()));
        info.setCustomerId(StringUtils.defaultString(info.getCustomerId()));
        dao.insert(info);

        return info.getId();
    }


    /**
     * 组装查询发货单主表条件信息
     *
     * @param queryShippingOrderDto 查询发货单主表dto
     * @return 查询发货单主表条件
     */
    private QueryWrapper<ShippingOrder> buildQueryWrapper(ShippingOrderQueryDto queryShippingOrderDto) {
        return QueryWrapperUtil.buildQueryWrapper(queryShippingOrderDto);
    }
}
