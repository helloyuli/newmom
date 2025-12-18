package com.cnatii.mom.common.product.client.fallback;

import com.cnatii.mom.common.product.client.OrderDetailsClient;
import com.cnatii.mom.common.product.dto.query.OrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.OrderDetailsViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 销售订单详情表
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Component
public class OrderDetailsClientFallback implements OrderDetailsClient {

    @Override
    public List<OrderDetailsViewDto> queryList(OrderDetailsQueryDto queryDto) {
        throw new RuntimeException("访问接口异常");
    }

    /**
     * 通过款式分别查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @Override
    public List<OrderDetailsViewDto> querySumCountByModelId(OrderDetailsQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 通过款号查询各个款的订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @Override
    public List<OrderDetailsViewDto> querySumCountByModelCode(OrderDetailsQueryDto queryDto) {
        throw new RuntimeException();
    }

    /**
     * 通过款式主键和货号来查询订单数量
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link OrderDetailsViewDto }>
     */
    @Override
    public List<OrderDetailsViewDto> querySumCountByModelIdAndArticleNo(OrderDetailsQueryDto queryDto) {
        throw new RuntimeException();
    }
}
