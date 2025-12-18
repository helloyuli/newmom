package com.cnatii.mom.product.biz.impl;

import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.cnatii.mom.common.mybatis.QueryWrapperUtil;
import com.cnatii.mom.common.product.dto.query.OrderAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAuditHisViewDto;
import com.cnatii.mom.product.biz.OrderAuditHisBiz;
import com.cnatii.mom.product.dao.OrderAuditHisDao;
import com.cnatii.mom.product.entity.OrderAuditHis;
import com.cnatii.mom.product.mapper.OrderAuditHisMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderAuditHisBizImpl extends ServiceImpl<OrderAuditHisDao, OrderAuditHis> implements OrderAuditHisBiz {

    @Resource
    private OrderAuditHisDao dao;

    @Override
    public PageInfo<OrderAuditHisViewDto> queryOrderPage(OrderAuditHisQueryDto queryDto) {
        if (queryDto.getIndex() != null && queryDto.getSize() != null) {
            PageHelper.startPage(queryDto.getIndex(), queryDto.getSize());
        } else {
            PageHelper.startPage(1, 20);
        }

        // 1、查询销售订单表列表信息
        List<OrderAuditHis> infoList = dao.selectList(buildQueryWrapper(queryDto));
        if (CollUtil.isEmpty(infoList)) {
            return null;
        }

        PageInfo<OrderAuditHis> srcPageInfo = new PageInfo<>(infoList);

        return OrderAuditHisMapper.INSTANCE.entityPage2ViewPage(srcPageInfo);
    }


    private QueryWrapper<OrderAuditHis> buildQueryWrapper(OrderAuditHisQueryDto queryDto) {

        return QueryWrapperUtil.buildQueryWrapper(queryDto);
    }
}
