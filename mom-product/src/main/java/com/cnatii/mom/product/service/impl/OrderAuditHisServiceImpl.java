package com.cnatii.mom.product.service.impl;


import cn.hutool.core.collection.CollectionUtil;
import com.cnatii.mom.common.product.dto.query.OrderAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAuditHisViewDto;
import com.cnatii.mom.product.biz.OrderAuditHisBiz;
import com.cnatii.mom.product.entity.OrderAuditHis;
import com.cnatii.mom.product.service.OrderAuditHisService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class OrderAuditHisServiceImpl implements OrderAuditHisService {

    @Resource
    private OrderAuditHisBiz orderAuditHisBiz;

    @Override
    public void addAuditRecord(List<String> idList, Boolean auditFlag) {
        if (CollectionUtil.isEmpty(idList)) {
            return;
        }

        List<OrderAuditHis> orderAuditHisAddDtos = idList.stream()
                .map(id -> OrderAuditHis.builder()
                        .orderId(id)
                        .auditType(auditFlag ? 1 : 0)
                        .auditDate(LocalDateTime.now())
                        .build())
                .toList();

        orderAuditHisBiz.saveBatch(orderAuditHisAddDtos);
    }

    @Override
    public PageInfo<OrderAuditHisViewDto> queryOrderAuditHisPage(OrderAuditHisQueryDto queryDto) {
        PageInfo<OrderAuditHisViewDto> pageInfo = orderAuditHisBiz.queryOrderPage(queryDto);
        if (pageInfo == null) {
            return null;
        }

        pageInfo.getList().forEach(his -> {
            his.setAuditTypeName(his.getAuditType() == 1 ? "审核" : "反审核");
        });
        return pageInfo;
    }
}
