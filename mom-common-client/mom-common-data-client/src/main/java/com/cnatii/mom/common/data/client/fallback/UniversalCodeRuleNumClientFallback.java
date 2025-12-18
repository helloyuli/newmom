package com.cnatii.mom.common.data.client.fallback;

import com.cnatii.mom.common.data.client.UniversalCodeRuleNumClient;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * 单号记录
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@Component
public class UniversalCodeRuleNumClientFallback implements UniversalCodeRuleNumClient {

    @Override
    public String getGeneralCode(String code, int num) {
        throw new RuntimeException();
    }

    @Override
    public String getCode(String code) {
        throw new RuntimeException();
    }

    @Override
    public List<String> getCodeList(String code, int num) {
        throw new RuntimeException();
    }
}
