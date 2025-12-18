package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.OperationRecordsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 采购销售订单操作记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-10
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_operation_records", contextId = "OperationRecordsClient", fallback = OperationRecordsClientFallback.class)
public interface OperationRecordsClient {

}
