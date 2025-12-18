package com.cnatii.mom.product.service;


import com.cnatii.mom.common.product.dto.query.OrderAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAuditHisViewDto;
import com.github.pagehelper.PageInfo;

import java.util.List;

public interface OrderAuditHisService {

    void addAuditRecord(List<String> idList, Boolean auditFlag);

    PageInfo<OrderAuditHisViewDto> queryOrderAuditHisPage(OrderAuditHisQueryDto queryOrderDetailsDto);
}
