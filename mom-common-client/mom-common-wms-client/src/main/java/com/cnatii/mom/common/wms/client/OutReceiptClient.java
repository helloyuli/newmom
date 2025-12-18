package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.OutReceiptClientFallback;
import com.cnatii.mom.common.wms.dto.query.OutReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.OutReceiptViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * WMS出库单 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_out_receipt", contextId = "OutReceiptClient", fallback = OutReceiptClientFallback.class)
public interface OutReceiptClient {

    /**
     * 自动出库 定时任务
     *
     * @author lifuhao
     * @date 2024/07/29 21:53:23
     */
    @PostMapping("/outReceiptScheduledTasks")
    public void outReceiptScheduledTasks();

    @PostMapping("/queryList")
    List<OutReceiptViewDto> queryList(@RequestBody OutReceiptQueryDto queryDto);

    @PostMapping("/page")
    PageInfo<OutReceiptViewDto> queryOutReceiptPage(@RequestBody OutReceiptQueryDto queryOutReceiptDto);

}
