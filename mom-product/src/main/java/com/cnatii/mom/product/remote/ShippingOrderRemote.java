package com.cnatii.mom.product.remote;

import cn.hutool.core.collection.CollUtil;
import com.cnatii.mom.common.account.client.AccountUserClient;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.data.client.DataBasicInfoConfigClient;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderViewDto;
import com.cnatii.mom.product.biz.PurchaseOrderDetailBiz;
import com.cnatii.mom.product.biz.ShippingOrderBiz;
import com.cnatii.mom.product.biz.ShippingOrderBiz;
import com.cnatii.mom.product.entity.ShippingOrder;
import com.cnatii.mom.product.mapper.ShippingOrderMapper;
import com.cnatii.mom.product.service.ShippingOrderService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 发货单 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/product_shipping_order")
public class ShippingOrderRemote {

    private final ShippingOrderBiz biz;
    private final ShippingOrderService service;

    /**
     * 查询发货单详情列表（不分页）
     *
     * @param shippingOrderQueryDto 查询发货单详情vo
     * @return 发货单详情列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询发货单详情列表")
    public List<ShippingOrderViewDto> queryList(@RequestBody ShippingOrderQueryDto shippingOrderQueryDto) {
        List<ShippingOrder> viewDtoList = biz.queryList(shippingOrderQueryDto);

        if (CollUtil.isEmpty(viewDtoList)) {

            return null;
        }
        return ShippingOrderMapper.INSTANCE.entityList2ViewDtoList(viewDtoList);
    }


    /**
     * 供应商回传发货明细信息
     *
     * @param shippingOrderDetailsAddDtos 供应商回传发货明细信息
     * @return 发货单详情列表
     */
    @PostMapping("/addShippingOrder")
    @Operation(summary = "供应商回传发货明细信息")
    public RestResult<String> addShippingOrder(@RequestBody List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtos) {
        return service.addShippingOrder(shippingOrderDetailsAddDtos);
    }
}
