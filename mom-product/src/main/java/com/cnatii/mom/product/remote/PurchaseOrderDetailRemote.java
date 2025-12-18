package com.cnatii.mom.product.remote;

import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

/**
 * <p>
 * 采购订单明细表 前端控制器
 * </p>
 *
 * @author lfh
 * @since 2024-07-03
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("/remote/productPurchaseOrderDetail")
public class PurchaseOrderDetailRemote {
    @Resource
    private PurchaseOrderDetailService purchaseOrderDetailService;


    /**
     * 查询采购订单明细表列表（不分页）
     *
     * @param queryPurchaseOrderDetailVo 查询采购订单明细表vo
     * @return 采购订单明细表列表
     */
    @PostMapping("/queryList")
    @Operation(summary = "根据条件查询采购订单明细表列表")
    public List<PurchaseOrderDetailViewDto> queryList(@RequestBody @Valid PurchaseOrderDetailQueryDto queryPurchaseOrderDetailVo) {
        return purchaseOrderDetailService.queryList(queryPurchaseOrderDetailVo);
    }


}
