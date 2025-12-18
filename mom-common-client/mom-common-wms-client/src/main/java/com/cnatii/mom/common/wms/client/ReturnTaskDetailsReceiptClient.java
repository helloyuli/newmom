package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.ReturnTaskDetailsReceiptClientFallback;
import org.springframework.cloud.openfeign.FeignClient;

/**
 * <p>
 * 退货任务明细(退货单) 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-12-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_return_task_details_receipt", contextId = "ReturnTaskDetailsReceiptClient", fallback = ReturnTaskDetailsReceiptClientFallback.class)
public interface ReturnTaskDetailsReceiptClient {

}
