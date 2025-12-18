package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesDevBomDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesPlanOrderDto;
import com.cnatii.mom.common.third.dto.zzmes.ThirdZZMesQueryOrderParam;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 赞助MES系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/zzmes", contextId = "ThirdZZMesClient")
public interface ThirdZZMesClient {

    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getOrderInfo")
    List<ThirdZZMesPlanOrderDto> getOrderInfo(@RequestBody ThirdZZMesQueryOrderParam queryDto);

    /**
     * @param queryDto
     * @return
     */
    @PostMapping("/getBom")
    List<ThirdZZMesDevBomDto> getBom(@RequestBody ThirdZZMesQueryOrderParam queryDto);
}
