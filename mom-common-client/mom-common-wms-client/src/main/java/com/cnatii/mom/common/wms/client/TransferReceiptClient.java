package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.TransferReceiptClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 物料调拨单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-08
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_transfer_receipt", contextId = "TransferReceiptClient", fallback = TransferReceiptClientFallback.class)
public interface TransferReceiptClient {

}
