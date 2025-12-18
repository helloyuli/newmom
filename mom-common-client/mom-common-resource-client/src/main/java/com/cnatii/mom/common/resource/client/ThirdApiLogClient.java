package com.cnatii.mom.common.resource.client;

import com.cnatii.mom.common.resource.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.resource.dto.add.ThirdApiLogAddDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * <p>
 * 衣拿api日志 服务类
 * </p>
 *
 * @author leon
 * @since 2023-10-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.resource.name}", path = "/remote/third/api/log", contextId = "InaApiLogClient")
public interface ThirdApiLogClient {
    /**
     * 异步保存日志
     *
     * @param addDto
     * @return
     */
    @PostMapping("/create")
    String asyncSaveThirdLog(@RequestBody ThirdApiLogAddDto addDto);

}
