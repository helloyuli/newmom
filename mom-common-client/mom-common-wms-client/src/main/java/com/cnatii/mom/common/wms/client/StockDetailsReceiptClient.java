package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.StockDetailsReceiptClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 库存详情表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-07-24
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_stock_details_receipt", contextId = "StockDetailsReceiptClient", fallback = StockDetailsReceiptClientFallback.class)
public interface StockDetailsReceiptClient {

}
