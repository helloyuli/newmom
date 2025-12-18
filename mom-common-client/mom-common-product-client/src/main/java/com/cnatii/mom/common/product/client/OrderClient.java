package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.OrderClientFallback;
import com.cnatii.mom.common.product.dto.query.OrderQueryDto;
import com.cnatii.mom.common.product.dto.query.ZZMesSyncParam;
import com.cnatii.mom.common.product.dto.view.OrderViewDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 销售订单表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_order", contextId = "OrderClient", fallback = OrderClientFallback.class)
public interface OrderClient {

    /**
     * 同步赞助MES
     */
    @PostMapping("/syncByZZMes")
    String syncByZZMes(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId, @RequestBody ZZMesSyncParam queryOrderDto);

    /**
     * 分页查询销售订单表列表
     *
     * @param queryOrderDto 查询顺序dto
     * @return {@link List }<{@link OrderViewDto }>
     * @author lifuhao
     * @date 2024/07/11 20:24:10
     */
    @PostMapping("/page")
    List<OrderViewDto> queryPage(@RequestBody @Valid OrderQueryDto queryOrderDto);

    /**
     * @Description: 按款式查询
     * @Author: sxm
     * @Date: 2024/8/7 15:28
     */
    @PostMapping("/queryList")
    List<OrderViewDto> queryList(@RequestBody @Valid OrderQueryDto queryOrderDto);
}
