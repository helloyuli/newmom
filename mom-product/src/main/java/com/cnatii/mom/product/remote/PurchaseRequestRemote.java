package com.cnatii.mom.product.remote;

import com.cnatii.mom.common.product.dto.add.PurchaseRequestAddDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.PurchaseRequestQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.product.dto.view.PurchaseRequestViewDto;
import com.cnatii.mom.product.biz.PurchaseRequestBiz;
import com.cnatii.mom.product.entity.PurchaseRequest;
import com.cnatii.mom.product.mapper.PurchaseRequestMapper;
import com.cnatii.mom.product.service.PurchaseOrderDetailService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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
@RequestMapping("/remote/product_purchase_request")
public class PurchaseRequestRemote {

    private final PurchaseRequestBiz purchaseRequestBiz;

    @PostMapping("/add")
    @Operation(summary = "新增采购申请信息")
    public Boolean add(@RequestBody @Valid PurchaseRequestAddDto addPurchaseRequestDto) {
        return purchaseRequestBiz.add(addPurchaseRequestDto);
    }

    @PostMapping("/queryList")
    @Operation(summary = "新增采购申请信息")
    public List<PurchaseRequestViewDto> queryList(@RequestBody @Valid PurchaseRequestQueryDto queryDto) {
        return PurchaseRequestMapper.INSTANCE.entityList2ViewDtoList(purchaseRequestBiz.queryList(queryDto));
    }


}
