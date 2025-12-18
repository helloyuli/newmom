package com.cnatii.mom.common.wms.client.fallback;

import com.cnatii.mom.common.wms.client.StockReceiptClient;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * WMS库存表
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@Component
public class StockReceiptClientFallback implements StockReceiptClient {

    @Override
    public List<StockReceiptViewDto> queryQuantity(StockReceiptQueryDto queryStockReceiptDto) {
        return new ArrayList<>();
    }

    @Override
    public List<StockReceiptViewDto> queryList(StockReceiptQueryDto queryStockReceiptDto) {
        return new ArrayList<>();
    }
}
