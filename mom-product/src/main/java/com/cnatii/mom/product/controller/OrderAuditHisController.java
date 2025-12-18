package com.cnatii.mom.product.controller;

import com.cnatii.mom.common.core.http.Page;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.OrderAuditHisQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderAuditHisViewDto;
import com.cnatii.mom.product.mapper.OrderAuditHisMapper;
import com.cnatii.mom.product.mapper.PageMapper;
import com.cnatii.mom.product.service.OrderAuditHisService;
import com.cnatii.mom.product.vo.output.OrderAuditHisGetVo;
import com.cnatii.mom.product.vo.query.OrderAuditHisQueryVo;
import com.github.pagehelper.PageInfo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@Slf4j
@RestController
@Validated
@RequestMapping("/order-audit-his")
@Tag(name = "销售订单审核记录")
public class OrderAuditHisController {

    @Resource
    private OrderAuditHisService orderAuditHisService;

    @PostMapping("/page")
    @Operation(summary = "根据条件分页查询销售订单审核列表")
    public RestResult<List<OrderAuditHisGetVo>> queryPage(@RequestBody @Valid OrderAuditHisQueryVo queryVo) {
        OrderAuditHisQueryDto queryOrderDetailsDto = OrderAuditHisMapper.INSTANCE.queryVo2Dto(queryVo);

        PageInfo<OrderAuditHisViewDto> pageInfo = orderAuditHisService.queryOrderAuditHisPage(queryOrderDetailsDto);

        List<OrderAuditHisGetVo> getVoList = new ArrayList<>();
        if (pageInfo != null) {
            getVoList = OrderAuditHisMapper.INSTANCE.viewDtoList2Vo(pageInfo.getList());
        }

        Page page = PageMapper.INSTANCE.mapping(pageInfo);
        return RestResult.success(getVoList, page);
    }

}
