package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.OutReceiptDetailClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 出库单明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-21
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_out_receipt_detail", contextId = "OutReceiptDetailClient", fallback = OutReceiptDetailClientFallback.class)
public interface OutReceiptDetailClient {

}
