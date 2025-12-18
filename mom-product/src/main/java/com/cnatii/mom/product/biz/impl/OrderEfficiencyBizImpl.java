package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.mybatis.VOUtil;
import com.cnatii.mom.common.product.dto.add.OrderEfficiencyAddDto;
import com.cnatii.mom.common.product.dto.modify.OrderEfficiencyModifyDto;
import com.cnatii.mom.common.product.dto.query.OrderEfficiencyQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderEfficiencyViewDto;
import com.cnatii.mom.product.biz.OrderEfficiencyBiz;
import com.cnatii.mom.product.dao.OrderEfficiencyDao;
import com.cnatii.mom.product.entity.OrderEfficiency;
import com.cnatii.mom.product.mapper.OrderEfficiencyMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 订单时效信息 服务实现类
 * </p>
 *
 * @author lfh
 * @since 2024-05-24
 */
@Service
public class OrderEfficiencyBizImpl extends ServiceImpl<OrderEfficiencyDao, OrderEfficiency> implements OrderEfficiencyBiz {

    private final OrderEfficiencyDao dao;

    @Autowired(required = false)
    public OrderEfficiencyBizImpl(OrderEfficiencyDao dao) {
        this.dao = dao;
    }


    /**
     * 新增订单时效信息信息
     *
     * @param addOrderEfficiencyDto 新增订单时效信息信息
     * @return 新增订单时效信息信息
     */
    @Override
    public Boolean add(OrderEfficiencyAddDto addOrderEfficiencyDto) {
        OrderEfficiency info = OrderEfficiencyMapper.INSTANCE.addDto2Entity(addOrderEfficiencyDto);
        if (addOrderEfficiencyDto.getIsAutoFillSpecial() != null && addOrderEfficiencyDto.getIsAutoFillSpecial()) {
            VOUtil.fillCreateSpecial(info);
        }
        if (addOrderEfficiencyDto.getIsAutoFill() != null && addOrderEfficiencyDto.getIsAutoFill()) {
            VOUtil.fillCreate(info);
        }
        //初始化默认值，避免有些字段为null
        info.setId(StringUtils.defaultString(info.getId()));
        info.setTeamPositioningId(StringUtils.defaultString(info.getTeamPositioningId()));
        info.setDataStyleClassifyId(StringUtils.defaultString(info.getDataStyleClassifyId()));

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增订单时效信息信息
     *
     * @param addOrderEfficiencyDtoList 批量新增订单时效信息信息
     * @return 批量新增订单时效信息信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<OrderEfficiencyAddDto> addOrderEfficiencyDtoList) {
        List<OrderEfficiency> infoList = OrderEfficiencyMapper.INSTANCE.addDtoList2Entity(addOrderEfficiencyDtoList);
        if (addOrderEfficiencyDtoList.get(0).getIsAutoFill() != null && addOrderEfficiencyDtoList.get(0).getIsAutoFill()) {
            VOUtil.fillCreateList(infoList);
        }
        for (OrderEfficiency info : infoList) {
            //初始化默认值，避免有些字段为null
            info.setId(StringUtils.defaultString(info.getId()));
            info.setTeamPositioningId(StringUtils.defaultString(info.getTeamPositioningId()));
            info.setDataStyleClassifyId(StringUtils.defaultString(info.getDataStyleClassifyId()));

        }
        return this.saveBatch(infoList);
    }


    /**
     * 更新订单时效信息信息
     *
     * @param modifyOrderEfficiencyDto 更新订单时效信息信息
     * @return 更新订单时效信息信息
     */
    @Override
    public Boolean update(OrderEfficiencyModifyDto modifyOrderEfficiencyDto) {
        OrderEfficiency info = OrderEfficiencyMapper.INSTANCE.modifyDto2Entity(modifyOrderEfficiencyDto);
        if (modifyOrderEfficiencyDto.getIsAutoFillSpecial() != null && modifyOrderEfficiencyDto.getIsAutoFillSpecial()) {
            VOUtil.fillUpdateSpecial(info);
        }
        if (modifyOrderEfficiencyDto.getIsAutoFill() != null && modifyOrderEfficiencyDto.getIsAutoFill()) {
            VOUtil.fillUpdate(info);
        }

        UpdateWrapper<OrderEfficiency> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OrderEfficiency::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除订单时效信息信息
     *
     * @param id 订单时效信息Id
     * @return 删除订单时效信息信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OrderEfficiency> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderEfficiency::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询订单时效信息 信息
     *
     * @param queryOrderEfficiencyDto 查询订单时效信息dto
     * @return 订单时效信息 信息
     */
    @Override
    public OrderEfficiency queryByModel(OrderEfficiencyQueryDto queryOrderEfficiencyDto) {
        QueryWrapper<OrderEfficiency> queryWrapper = buildQueryWrapper(queryOrderEfficiencyDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据订单时效信息ID查询订单时效信息信息
     *
     * @param id 订单时效信息ID
     * @return 根据订单时效信息ID查询订单时效信息信息
     */
    @Override
    public OrderEfficiency queryById(String id) {
        QueryWrapper<OrderEfficiency> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderEfficiency::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询订单时效信息列表（不分页）
     *
     * @param queryOrderEfficiencyDto 查询订单时效信息dto
     * @return 订单时效信息列表
     */
    @Override
    public List<OrderEfficiency> queryList(OrderEfficiencyQueryDto queryOrderEfficiencyDto) {

        // 1、查询订单时效信息列表信息
        return dao.selectList(buildQueryWrapper(queryOrderEfficiencyDto));
    }


    /**
     * 分页查询订单时效信息列表
     *
     * @param queryOrderEfficiencyDto 查询订单时效信息dto
     * @return 订单时效信息列表
     */
    @Override
    public PageInfo<OrderEfficiencyViewDto> queryOrderEfficiencyPage(OrderEfficiencyQueryDto queryOrderEfficiencyDto) {
        if (queryOrderEfficiencyDto.getIndex() != null && queryOrderEfficiencyDto.getSize() != null) {
            PageHelper.startPage(queryOrderEfficiencyDto.getIndex(), queryOrderEfficiencyDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询订单时效信息列表信息
        List<OrderEfficiency> infoList = dao.selectList(buildQueryWrapper(queryOrderEfficiencyDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OrderEfficiency> srcPageInfo = new PageInfo<>(infoList);

        return OrderEfficiencyMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }

    /**
     * 批量删除
     *
     * @param collect 收集
     * @return {@link Boolean }
     * @author lifuhao
     * @date 2024/05/25 10:06:20
     */
    @Override
    public Boolean batchDelete(List<String> collect) {
        QueryWrapper<OrderEfficiency> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().in(OrderEfficiency::getId, collect);
        return dao.delete(queryWrapper) > 0;
    }


    /**
     * 组装查询订单时效信息条件信息
     *
     * @param queryOrderEfficiencyDto 查询订单时效信息dto
     * @return 查询订单时效信息条件
     */
    private QueryWrapper<OrderEfficiency> buildQueryWrapper(OrderEfficiencyQueryDto queryOrderEfficiencyDto) {


        return QueryWrapperUtil.buildQueryWrapper(queryOrderEfficiencyDto);
    }
}
