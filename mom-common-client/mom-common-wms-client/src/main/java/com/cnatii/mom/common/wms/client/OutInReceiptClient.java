package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.OutInReceiptClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * WMS出入库汇总 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_out_in_receipt", contextId = "OutInReceiptClient", fallback = OutInReceiptClientFallback.class)
public interface OutInReceiptClient {

}
