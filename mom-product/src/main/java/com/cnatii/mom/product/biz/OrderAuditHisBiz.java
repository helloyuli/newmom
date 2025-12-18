package com.cnatii.mom.product.biz;

import com.baomidou.mybatisplus.extension.service.IService;
import com.cnatii.mom.common.product.dto.query.OrderAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAuditHisViewDto;
import com.cnatii.mom.product.entity.OrderAuditHis;
import com.github.pagehelper.PageInfo;


public interface OrderAuditHisBiz extends IService<OrderAuditHis> {


    PageInfo<OrderAuditHisViewDto> queryOrderPage(OrderAuditHisQueryDto queryDto);
}
