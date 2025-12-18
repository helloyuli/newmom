package com.cnatii.mom.common.product.client;

import com.cnatii.mom.common.product.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.product.client.fallback.ProductBiweeklyPlanItemClientFallback;
import com.cnatii.mom.common.product.dto.modify.BiweeklyPlanItemModifyDto;
import com.cnatii.mom.common.product.dto.query.BiweeklyPlanItemQueryDto;
import com.cnatii.mom.common.product.dto.view.BiweeklyPlanItemViewDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * 双周计划明细表 服务类
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.product.name}", path = "/remote/product_biweekly_plan_item", contextId = "ProductBiweeklyPlanItemClient", fallback = ProductBiweeklyPlanItemClientFallback.class)
public interface ProductBiweeklyPlanItemClient {


    /**
     * 查询看板同步-双周计划排产  (按照产线、款式分组)
     *
     * @param queryDto
     * @return
     */
    @PostMapping("/queryKanBanSyncList")
    List<BiweeklyPlanItemViewDto> queryKanBanSyncList(@RequestBody BiweeklyPlanItemQueryDto queryDto);

    /**
     * 查询列表
     *
     * @param queryDto 查询dto
     * @return {@link List }<{@link BiweeklyPlanItemViewDto }>
     */
    @PostMapping("/queryList")
    List<BiweeklyPlanItemViewDto> queryList(@RequestBody BiweeklyPlanItemQueryDto queryDto);

    /**
     * 批量修改
     * @param updateList
     * @return
     */
    @PostMapping("/updateBatchById")
    Boolean updateBatchById(@RequestBody List<BiweeklyPlanItemModifyDto> updateList);
}
