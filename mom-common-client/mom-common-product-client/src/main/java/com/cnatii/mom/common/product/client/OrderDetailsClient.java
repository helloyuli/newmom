package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.OrderDetailsClientFallback;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 销售订单详情表 服务类
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_order_details", contextId = "OrderDetailsClient", fallback = OrderDetailsClientFallback.class)
public interface OrderDetailsClient {
    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @PostMapping("/queryList")
    List<OrderDetailsViewDto> queryList(@RequestBody OrderDetailsQueryDto queryDto);

    /**
     * 通过款式分别查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @PostMapping("/querySumCountByModelId")
    List<OrderDetailsViewDto> querySumCountByModelId(@RequestBody OrderDetailsQueryDto queryDto);

    /**
     * 通过款号查询各个款的订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @PostMapping("/querySumCountByModelCode")
    List<OrderDetailsViewDto> querySumCountByModelCode(@RequestBody OrderDetailsQueryDto queryDto);

    /**
     * 通过款式主键和货号来查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @PostMapping("/querySumCountByModelIdAndArticleNo")
    List<OrderDetailsViewDto> querySumCountByModelIdAndArticleNo(@RequestBody OrderDetailsQueryDto queryDto);
}
