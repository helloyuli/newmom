package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.DeliveryReceiptClientFallback;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * WMS收货单主表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_delivery_receipt", contextId = "DeliveryReceiptClient", fallback = DeliveryReceiptClientFallback.class)
public interface DeliveryReceiptClient {


    /**
     * 批量新增收货单
     *
     * @param deliveryReceiptAddDtoList 收货单信息
     * @return 新增的收货单ID
     */
    @PostMapping("/batchAdd")
    Boolean batchAdd(@RequestBody List<DeliveryReceiptAddDto> deliveryReceiptAddDtoList);

    /**
     * 批量修改收货单
     *
     * @param deliveryReceiptUpdateDtos 收货单信息
     * @return
     */
    @PostMapping("/batchUpdate")
    Boolean batchUpdate(@RequestBody List<DeliveryReceiptViewDto> deliveryReceiptUpdateDtos);


    /**
     * 批量新增收货单
     *
     * @param queryDeliveryReceiptDto 收货单信息
     * @return 新增的收货单ID
     */
    @PostMapping("/queryList")
    List<DeliveryReceiptViewDto> queryList(@RequestBody DeliveryReceiptQueryDto queryDeliveryReceiptDto);

}
