package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ShippingOrderDetailsClientFallback;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import jakarta.validation.Valid;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 发货单详情 服务类
 * </p>
 *
 * @author lfh
 * @since 2024-05-13
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/productShippingOrderDetails", contextId = "ShippingOrderDetailsClient", fallback = ShippingOrderDetailsClientFallback.class)
public interface ShippingOrderDetailsClient {
    /**
     * 根据id查询发货单详情
     *
     * @param id 发货单详情id
     * @return 发货单详情
     */
    @GetMapping("/queryById/{id}")
    ShippingOrderDetailsViewDto queryById(@PathVariable("id") String id);

    /**
     * 查询发货单详情列表（不分页）
     *
     * @param shippingOrderDetailsQueryDto 查询发货单详情vo
     * @return 发货单详情列表
     */
    @PostMapping("/queryList")
    List<ShippingOrderDetailsViewDto> queryList(@RequestBody ShippingOrderDetailsQueryDto shippingOrderDetailsQueryDto);


    /**
     * 更新发货单详情
     *
     * @param shippingOrderDetailsViewDto 更新发货单详情vo
     * @return 更新结果
     */
    @PutMapping("/update")
    Boolean update(@RequestBody @Valid ShippingOrderDetailsViewDto shippingOrderDetailsViewDto);

    /**
     * 到货日期提前一条通知仓储负责人和采购负责人 （定时筛选执行）
     *
     * @author lifuhao
     * @date 2024/11/26 19:29:34
     */
    @PutMapping("/arrivalDateScheduledTasks")
    void arrivalDateScheduledTasks();


    @PostMapping("/batchUpdatesupplierQrCode")
    RestResult<String> batchUpdatesupplierQrCode(@RequestBody List<ShippingOrderDetailsAddDto> shippingOrderDetailsViewDtoList);
}
