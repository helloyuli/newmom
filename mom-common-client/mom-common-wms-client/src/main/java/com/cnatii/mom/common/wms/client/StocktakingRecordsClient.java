package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.StocktakingRecordsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 盘点记录 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_stocktaking_records", contextId = "StocktakingRecordsClient", fallback = StocktakingRecordsClientFallback.class)
public interface StocktakingRecordsClient {

}
