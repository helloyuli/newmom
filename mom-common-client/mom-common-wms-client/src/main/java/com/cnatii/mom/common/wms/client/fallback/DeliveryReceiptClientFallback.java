package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.wms.client.DeliveryReceiptClient;
import com.cnatii.mom.common.wms.dto.add.DeliveryReceiptAddDto;
import com.cnatii.mom.common.wms.dto.query.DeliveryReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.DeliveryReceiptViewDto;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * WMS收货单主表
 * </p>
 *
 * @author lfh
 * @since 2024-04-12
 */
@Component
public class DeliveryReceiptClientFallback implements DeliveryReceiptClient {

    @Override
    public Boolean batchAdd(List<DeliveryReceiptAddDto> deliveryReceiptAddDtoList) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public Boolean batchUpdate(List<DeliveryReceiptViewDto> deliveryReceiptUpdateDtos) {
        throw new RuntimeException("访问接口异常");
    }

    @Override
    public List<DeliveryReceiptViewDto> queryList(DeliveryReceiptQueryDto queryDeliveryReceiptDto) {
        throw new RuntimeException("访问接口异常");
    }
}
