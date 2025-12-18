package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.OutInDetailsClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 出入库明细 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-06-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_out_in_details", contextId = "OutInDetailsClient", fallback = OutInDetailsClientFallback.class)
public interface OutInDetailsClient {

}
