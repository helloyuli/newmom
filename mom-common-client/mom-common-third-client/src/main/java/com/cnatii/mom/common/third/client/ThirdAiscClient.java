package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscOrderFobDto;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscQueryOrderFobParam;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscOrderDto;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscQueryOrderParam;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * AISC系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/aisc", contextId = "ThirdAiscClient")
public interface ThirdAiscClient {

    /**
     * 获取订单
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/getOrderInfo")
    List<ThirdAiscOrderDto> getOrderInfo(@RequestBody ThirdAiscQueryOrderParam queryDto);


    /**
     * 获取最终订单信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdAiscOrderDto }>
     * @author lifuhao
     * @date 2024/12/05 10:37:59
     */
    @PostMapping("/getFinalOrderInfo")
    public List<ThirdAiscOrderDto> getFinalOrderInfo(@RequestBody ThirdAiscQueryOrderParam queryDto);


    /**
     *  获取订单FOB
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdAiscOrderFobDto }>
     */
    @PostMapping("/getOrderFob")
    List<ThirdAiscOrderFobDto> getOrderFob(@RequestBody ThirdAiscQueryOrderFobParam queryDto);
}
