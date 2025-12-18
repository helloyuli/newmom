package com.cnatii.mom.product.remote;


import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import com.cnatii.mom.product.service.OrderService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


/**
 * <p>
 * 描述：订单详情远程服务
 * 创建人: lifuhao
 * 创建时间: 2024/07/11 20:20:41
 */
@RestController
@RequestMapping("/remote/product_order")
public class OrderRemote {
    @Resource
    private OrderService service;

    /**
     * 同步赞助MES
     */
    @PostMapping("/syncByZZMes")
    public String syncByZZMes(@RequestBody ThirdZZMesQueryOrderParam queryOrderDto) {
        return service.syncOrderInfoByZZMes(queryOrderDto);
    }

    /**
     * 分页查询销售订单表列表
     *
     * @param queryOrderDto 查询顺序dto
     * @return {@link List }<{@link OrderViewDto }>
     * @author lifuhao
     * @date 2024/07/11 20:24:10
     */
    @PostMapping("/page")
    public List<OrderViewDto> queryPage(@RequestBody @Valid OrderQueryDto queryOrderDto) {
        PageInfo<OrderViewDto> pageInfo = service.queryPage(queryOrderDto);
        return pageInfo.getList();
    }


    /**
     * @Description: 按款式查询
     * @Author: sxm
     * @Date: 2024/8/7 15:28
     */
    @PostMapping("/queryList")
    List<OrderViewDto> queryList(@RequestBody @Valid OrderQueryDto queryOrderDto) {
        return service.queryList(queryOrderDto);
    }
}
