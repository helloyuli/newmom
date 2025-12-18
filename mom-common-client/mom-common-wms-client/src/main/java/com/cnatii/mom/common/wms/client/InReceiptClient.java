package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.InReceiptClientFallback;
import com.cnatii.mom.common.wms.dto.query.InReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.InReceiptViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * WMS入库单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-18
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_in_receipt", contextId = "InReceiptClient", fallback = InReceiptClientFallback.class)
public interface InReceiptClient {

    @PostMapping("/queryList")
    List<InReceiptViewDto> queryList(@RequestBody InReceiptQueryDto queryDto);


    @PostMapping("/page")
    PageInfo<InReceiptViewDto> queryInReceiptPage(@RequestBody InReceiptQueryDto queryInReceiptDto);


}
