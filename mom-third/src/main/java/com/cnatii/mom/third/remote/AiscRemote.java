package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.third.dto.aisc.ThirdAiscOrderDto;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscOrderFobDto;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscQueryOrderFobParam;
import com.cnatii.mom.common.third.dto.aisc.ThirdAiscQueryOrderParam;
import com.cnatii.mom.third.service.AiscService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * EScm调度器
 *
 * @author zhuangwj
 * @date 2023/09/27
 */
@RestController
@RequestMapping("/remote/third/aisc")
public class AiscRemote {
    @Resource
    private AiscService aiscService;


    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getOrderInfo")
    public List<ThirdAiscOrderDto> getOrderInfo(@RequestBody ThirdAiscQueryOrderParam queryDto) {
        return aiscService.getOrderInfo(queryDto);
    }

    /**
     * 获取最终订单信息
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdAiscOrderDto }>
     * @author lifuhao
     * @date 2024/12/05 10:37:59
     */
    @PostMapping("/getFinalOrderInfo")
    public List<ThirdAiscOrderDto> getFinalOrderInfo(@RequestBody ThirdAiscQueryOrderParam queryDto) {
        return aiscService.getFinalOrderInfo(queryDto);
    }


    /**
     * 获取订单FOB
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link ThirdAiscOrderDto }>
     */
    @PostMapping("/getOrderFob")
    public List<ThirdAiscOrderFobDto> getOrderFob(@RequestBody ThirdAiscQueryOrderFobParam queryDto) {
        return aiscService.getOrderFob(queryDto);
    }
}
