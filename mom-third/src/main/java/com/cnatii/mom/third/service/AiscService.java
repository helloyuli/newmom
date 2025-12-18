package com.cnatii.mom.third.service;

import com.cnatii.mom.common.third.dto.aisc.*;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-22
 */
public interface AiscService {
    /**
     * *
     * 获取订单信息
     *
     * @param queryDto
     * @return
     */
    List<ThirdAiscOrderDto> getOrderInfo(ThirdAiscQueryOrderParam queryDto);
    /**
     * *
     * 回写订单进度数据
     *
     * @param param
     * @return
     */
    void receiveOrderData(List<ThirdAiscReceiveOrderDataParam> param);

    /**
     * 获取最终订单信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdAiscOrderDto }>
     * @author lifuhao
     * @date 2024/12/05 10:36:42
     */
    List<ThirdAiscOrderDto> getFinalOrderInfo(ThirdAiscQueryOrderParam queryDto);

    /**
     *  获取订单信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdAiscOrderDto }>
     */
    List<ThirdAiscOrderFobDto> getOrderFob(ThirdAiscQueryOrderFobParam queryDto);
}
