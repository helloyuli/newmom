package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.client.fallback.ThirdTaHangerFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.Map;

/**
 * <p>
 * 同安圣瑞斯吊挂接口
 * </p>
 *
 * @author csy
 * @since 2025-12-08
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/taHanger", contextId = "ThirdTaHangerClient", fallback = ThirdTaHangerFallback.class)
public interface ThirdTaHangerClient {

    /**
     * 获取圣瑞斯吊挂接口登录token
     *
     * @return token
     */
    @PostMapping("/getSunriseToken")
    String getSunriseToken();

    /**
     * 新增制单信息
     *
     * @param paramMap 新增制单信息
     * @return Boolean
     */
    @PostMapping("/addMom")
    Boolean addMom(Map<String, Object> paramMap);
}
