package com.cnatii.mom.common.wms.client;

import com.cnatii.mom.common.wms.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.wms.client.fallback.StockReceiptClientFallback;
import com.cnatii.mom.common.wms.dto.query.StockReceiptQueryDto;
import com.cnatii.mom.common.wms.dto.view.StockReceiptViewDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * WMS库存表 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-04-20
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.wms.name}", path = "/remote/wms_stock_receipt", contextId = "StockReceiptClient", fallback = StockReceiptClientFallback.class)
public interface StockReceiptClient {

    /**
     * 查询WMS库存表列表（不分页）
     *
     * @param queryStockReceiptDto 查询WMS库存表vo
     * @return WMS库存表列表
     */
    @PostMapping("/queryQuantity")
    public List<StockReceiptViewDto> queryQuantity(@RequestBody @Valid StockReceiptQueryDto queryStockReceiptDto);


    /**
     * 查询WMS库存表列表（不分页）
     *
     * @param queryStockReceiptDto 查询WMS库存表vo
     * @return WMS库存表列表
     */
    @PostMapping("/queryList")
    public List<StockReceiptViewDto> queryList(@RequestBody @Valid StockReceiptQueryDto queryStockReceiptDto);

}
