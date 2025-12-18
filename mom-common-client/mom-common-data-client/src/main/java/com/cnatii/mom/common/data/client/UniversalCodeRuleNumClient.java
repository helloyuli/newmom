package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.UniversalCodeRuleNumClientFallback;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * <p>
 * 单号记录 服务类
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-15
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_universal_code_rule_num", contextId = "UniversalCodeRuleNumClient", fallback = UniversalCodeRuleNumClientFallback.class)
public interface UniversalCodeRuleNumClient {
    /**
     * 获取一般流水号
     *
     * @param code 流水的唯一标识符
     * @param num  流水号位数
     * @return general code
     */
    @GetMapping(value = "/generalCode")
    String getGeneralCode(@RequestParam("code") String code, @RequestParam("num") int num);

    /**
     * 获取编号
     *
     * @param code the code
     * @return the b code
     */
    @GetMapping(value = "/getCode")
    String getCode(@RequestParam("code") String code);

    /**
     * 批量获取指定数量的编号
     *
     * @param code the code
     * @param num  the num
     * @return the b codes
     */
    @GetMapping(value = "/getCodeList")
    List<String> getCodeList(@RequestParam("code") String code,
                             @RequestParam("num") int num);
}
