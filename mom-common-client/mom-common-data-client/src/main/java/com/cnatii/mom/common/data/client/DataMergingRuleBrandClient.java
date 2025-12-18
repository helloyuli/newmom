package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.DataMergingRuleBrandClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 合并规则品牌表 服务类
 * </p>
 *
 * @author hcy
 * @since 2023-11-02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_merging_rule_brand", contextId = "DataMergingRuleBrandClient", fallback = DataMergingRuleBrandClientFallback.class)
public interface DataMergingRuleBrandClient {

}
