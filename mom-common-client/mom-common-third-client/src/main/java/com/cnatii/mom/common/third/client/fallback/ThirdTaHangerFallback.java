package com.cnatii.mom.common.third.client.fallback;

import com.cnatii.mom.common.third.client.ThirdTaHangerClient;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * <p>
 * 同安圣瑞斯吊挂接口
 * </p>
 *
 * @author csy
 * @since 2025-12-08
 */
@Component
public class ThirdTaHangerFallback implements ThirdTaHangerClient {

    /**
     * 获取圣瑞斯吊挂接口登录token
     *
     * @return
     */
    @Override
    public String getSunriseToken() {
        throw new RuntimeException("获取同安圣瑞斯吊挂token失败");
    }

    /**
     * 新增制单信息
     *
     * @param paramMap 新增制单信息
     * @return Boolean
     */
    @Override
    public Boolean addMom(Map<String, Object> paramMap) {
        throw new RuntimeException("新增同安圣瑞斯吊挂制单失败");
    }
}
