package com.cnatii.mom.common.data.client;

import com.cnatii.mom.common.data.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.data.client.fallback.PurchaseUnitClientFallback;
import com.cnatii.mom.common.data.dto.query.PurchaseUnitQueryDto;
import com.cnatii.mom.common.data.dto.view.PurchaseUnitViewDto;
import com.github.pagehelper.PageInfo;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 计量单位采购单位关联表 服务类
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.data.name}", path = "/remote/data_purchase_unit", contextId = "PurchaseUnitClient", fallback = PurchaseUnitClientFallback.class)
public interface PurchaseUnitClient {

    /**
     *  根据条件查询采购单位列表
     *
     * @param queryDto 查询参数
     * @return {@link List }<{@link PurchaseUnitViewDto }>
     */
    @PostMapping(value = "/queryList")
    List<PurchaseUnitViewDto> queryList(@RequestBody PurchaseUnitQueryDto queryDto);

}
