package com.cnatii.mom.common.account.client;

import com.cnatii.mom.common.account.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.account.client.fallback.CommonButtonClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 公共按钮表 服务类
 * </p>
 *
 * @author WangY
 * @since 2024-03-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.account.name}", path = "/remote/account_common_button", contextId = "CommonButtonClient", fallback = CommonButtonClientFallback.class)
public interface CommonButtonClient {

}
