package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.FinishedTransferRecordClientFallback;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 成品仓调拨记录表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_finished_transfer_record", contextId = "FinishedTransferRecordClient", fallback = FinishedTransferRecordClientFallback.class)
public interface FinishedTransferRecordClient {

}
