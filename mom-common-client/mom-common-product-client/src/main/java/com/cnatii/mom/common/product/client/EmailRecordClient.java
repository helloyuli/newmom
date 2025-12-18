package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.EmailRecordClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 采购订单邮件记录表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_email_record", contextId = "EmailRecordClient", fallback = EmailRecordClientFallback.class)
public interface EmailRecordClient {

}
