package com.cnatii.mom.data.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.data.dto.add.DataOrderLevelAddDto;
import com.cnatii.mom.common.data.dto.modify.DataOrderLevelModifyDto;
import com.cnatii.mom.common.data.dto.query.DataOrderLevelQueryDto;
import com.cnatii.mom.common.data.dto.view.DataOrderLevelViewDto;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.data.biz.OrderLevelBiz;
import com.cnatii.mom.data.dao.OrderLevelDao;
import com.cnatii.mom.data.entity.OrderLevel;
import com.cnatii.mom.data.mapper.OrderLevelMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * <p>
 * 订单系数 服务实现类
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Service
public class OrderLevelBizImpl extends ServiceImpl<OrderLevelDao, OrderLevel> implements OrderLevelBiz {

    private final OrderLevelDao dao;

    @Autowired(required = false)
    public OrderLevelBizImpl(OrderLevelDao dao) {
        this.dao = dao;
    }


    /**
     * 新增订单系数信息
     *
     * @param addOrderLevelDto 新增订单系数信息
     * @return 新增订单系数信息
     */
    @Override
    public Boolean add(DataOrderLevelAddDto addOrderLevelDto) {
        OrderLevel info = OrderLevelMapper.INSTANCE.addDto2Entity(addOrderLevelDto);

        info.setId(StringUtils.defaultString(info.getId()));
        info.setMemo(StringUtils.defaultString(info.getMemo()));
        

        return dao.insert(info) > 0;
    }


    /**
     * 批量新增订单系数信息
     *
     * @param addOrderLevelDtoList 批量新增订单系数信息
     * @return 批量新增订单系数信息
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Boolean batchAdd(List<DataOrderLevelAddDto> addOrderLevelDtoList) {
        List<OrderLevel> infoList = OrderLevelMapper.INSTANCE.addDtoList2Entity(addOrderLevelDtoList);

        int size = infoList.size();
        int count = 0;
        for (OrderLevel info : infoList) {
            info.setId(StringUtils.defaultString(info.getId()));
            info.setMemo(StringUtils.defaultString(info.getMemo()));
            


            count += dao.insert(info);
        }
        return size == count;
    }


    /**
     * 更新订单系数信息
     *
     * @param modifyOrderLevelDto 更新订单系数信息
     * @return 更新订单系数信息
     */
    @Override
    public Boolean update(DataOrderLevelModifyDto modifyOrderLevelDto) {
        OrderLevel info = OrderLevelMapper.INSTANCE.modifyDto2Entity(modifyOrderLevelDto);


        UpdateWrapper<OrderLevel> updateWrapper = new UpdateWrapper<>();
        updateWrapper.lambda().eq(OrderLevel::getId, info.getId());
        return dao.update(info, updateWrapper) > 0;
    }


    /**
     * 删除订单系数信息
     *
     * @param id 订单系数Id
     * @return 删除订单系数信息
     */
    @Override
    public Boolean delete(String id) {
        QueryWrapper<OrderLevel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderLevel::getId, id);
        return dao.delete(queryWrapper) > 0;
    }

    /**
     * 根据条件查询订单系数 信息
     *
     * @param queryOrderLevelDto 查询订单系数dto
     * @return 订单系数 信息
     */
    @Override
    public OrderLevel queryByModel(DataOrderLevelQueryDto queryOrderLevelDto) {
        QueryWrapper<OrderLevel> queryWrapper = buildQueryWrapper(queryOrderLevelDto);
        queryWrapper.last("limit 1");
        return dao.selectOne(queryWrapper);
    }

    /**
     * 根据订单系数ID查询订单系数信息
     *
     * @param id 订单系数ID
     * @return 根据订单系数ID查询订单系数信息
     */
    @Override
    public OrderLevel queryById(String id) {
        QueryWrapper<OrderLevel> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(OrderLevel::getId, id);
        return dao.selectOne(queryWrapper);
    }


    /**
     * 查询订单系数列表（不分页）
     *
     * @param queryOrderLevelDto 查询订单系数dto
     * @return 订单系数列表
     */
    @Override
    public List<OrderLevel> queryList(DataOrderLevelQueryDto queryOrderLevelDto) {

        // 1、查询订单系数列表信息
        return dao.selectList(buildQueryWrapper(queryOrderLevelDto));
    }


    /**
     * 分页查询订单系数列表
     *
     * @param queryOrderLevelDto 查询订单系数dto
     * @return 订单系数列表
     */
    @Override
    public PageInfo<DataOrderLevelViewDto> queryOrderLevelPage(DataOrderLevelQueryDto queryOrderLevelDto) {
        if (queryOrderLevelDto.getIndex() != null && queryOrderLevelDto.getSize() != null) {
            PageHelper.startPage(queryOrderLevelDto.getIndex(), queryOrderLevelDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询订单系数列表信息
        List<OrderLevel> infoList = dao.selectList(buildQueryWrapper(queryOrderLevelDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OrderLevel> srcPageInfo = new PageInfo<>(infoList);

        return OrderLevelMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    /**
     * 组装查询订单系数条件信息
     *
     * @param queryOrderLevelDto 查询订单系数dto
     * @return 查询订单系数条件
     */
    private QueryWrapper<OrderLevel> buildQueryWrapper(DataOrderLevelQueryDto queryOrderLevelDto) {
        QueryWrapper<OrderLevel> queryWrapper = QueryWrapperUtil.buildQueryWrapper(queryOrderLevelDto);
        if (queryOrderLevelDto.getOrderNumberBegin()!= null){
            queryWrapper.ge("order_number_begin", queryOrderLevelDto.getOrderNumberBegin());
        }
        if (queryOrderLevelDto.getOrderNumberEnd() != null) {

            queryWrapper.le("order_number_end", queryOrderLevelDto.getOrderNumberEnd());
        }
        return queryWrapper;
    }
}
