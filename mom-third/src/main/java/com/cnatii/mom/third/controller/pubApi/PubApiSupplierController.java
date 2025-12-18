package com.cnatii.mom.third.controller.pubApi;


import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.core.http.RestResult;
import com.cnatii.mom.common.product.client.PurchaseOrderDetailClient;
import com.cnatii.mom.common.product.client.ShippingOrderClient;
import com.cnatii.mom.common.product.client.ShippingOrderDetailsClient;
import com.cnatii.mom.common.product.dto.add.ShippingOrderDetailsAddDto;
import com.cnatii.mom.common.product.dto.query.PurchaseOrderDetailQueryDto;
import com.cnatii.mom.common.product.dto.query.ShippingOrderDetailsQueryDto;
import com.cnatii.mom.common.product.dto.view.PurchaseOrderDetailViewDto;
import com.cnatii.mom.common.product.dto.view.ShippingOrderDetailsViewDto;
import com.cnatii.mom.third.mapper.PubApiPurchaseOrderMapper;
import com.cnatii.mom.third.mapper.PubApiShippingOrderDetailMapper;
import com.cnatii.mom.third.service.impl.CommonLogic;
import com.cnatii.mom.third.vo.input.PubApiShippingOrderDetailPostVo;
import com.cnatii.mom.third.vo.input.PubApiSupplierQrcodePostVo;
import com.cnatii.mom.third.vo.output.PubApiPurchaseOrderGetVo;
import com.cnatii.mom.third.vo.output.PubApiShippingOrderDetailGetVo;
import com.cnatii.mom.third.vo.query.PubApiPurchaseOrderDetailQueryVo;
import com.cnatii.mom.third.vo.query.PubApiShippingOrderDetailQueryVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * pub-api供应商接口平台
 *
 * @author WangY
 * @date 2025/01/08
 */
@Slf4j
@RestController
@Validated
@Tag(name = "api-供应商接口平台")
@RequestMapping(GlobalConstants.PUB_API_ROUTE + "/supplier")
public class PubApiSupplierController {

    @Resource
    private CommonLogic commonLogic;

    @Resource
    private PurchaseOrderDetailClient purchaseOrderDetailClient;

    @Resource
    private ShippingOrderDetailsClient shippingOrderDetailsClient;

    @Resource
    private ShippingOrderClient shippingOrderClient;


    @PostMapping("/queryPurchaseOrderDetailList")
    @Operation(summary = "供应商获取订单明细接口")
    public RestResult<List<PubApiPurchaseOrderGetVo>> queryPurchaseOrderDetailList(HttpServletRequest request,
                                                                                   @RequestBody PubApiPurchaseOrderDetailQueryVo queryVo) {
        if (commonLogic.checkSign(request)) {
            return RestResult.fail("验签错误");
        }
        if (commonLogic.supplierVerify(request)){
            return RestResult.fail("供应商认证失败");
        }
        //至少有一个查询条件
        boolean check = StrUtil.isNotBlank(queryVo.getPurchaseOrderNumber()) || StrUtil.isNotBlank(queryVo.getMaterialName())
                || StrUtil.isNotBlank(queryVo.getEqMaterialName())
                || StrUtil.isNotBlank(queryVo.getModelCode())
                || StrUtil.isNotBlank(queryVo.getQuarterDictionaryDetailCode())
                || StrUtil.isNotBlank(queryVo.getArticleNo())
                || StrUtil.isNotBlank(queryVo.getMaterialsFactory())
                || StrUtil.isNotBlank(queryVo.getEqMaterialsFactory())
                || queryVo.getRowNo() != null;
        if (!check){
           return RestResult.fail("至少有一个查询条件");
        }

        PurchaseOrderDetailQueryDto queryDto = PubApiPurchaseOrderMapper.INSTANCE.pubApiQueryVo2Dto(queryVo);
        String appId = request.getHeader("appId");
        if (StrUtil.isNotBlank(appId)){
            queryDto.setAppId(appId);
        }
        List<PurchaseOrderDetailViewDto> viewDtoList = purchaseOrderDetailClient.queryList(queryDto);
        if (CollUtil.isEmpty(viewDtoList)) {
            return RestResult.fail("查询数据为空");
        }
        List<PubApiPurchaseOrderGetVo> getList = PubApiPurchaseOrderMapper.INSTANCE.detailDtoList2PubApiVoList(viewDtoList);
        return RestResult.success(getList);
    }

    @PostMapping("/addShippingOrder")
    @Operation(summary = "供应商回传发货明细接口")
    public RestResult<String> addShippingOrder(HttpServletRequest request,
                                               @RequestBody List<PubApiShippingOrderDetailPostVo> postList) {
        if (commonLogic.checkSign(request)) {
            return RestResult.fail("验签错误");
        }
        if (commonLogic.supplierVerify(request)){
            return RestResult.fail("供应商认证失败");
        }

        List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtoList =
                PubApiShippingOrderDetailMapper.INSTANCE.pubApiPostList2DtoList(postList);
        String appId = request.getHeader("appId");
        for (ShippingOrderDetailsAddDto shippingOrderDetailsAddDto : shippingOrderDetailsAddDtoList) {
            shippingOrderDetailsAddDto.setAppId(appId);
        }

        return shippingOrderClient.addShippingOrder(shippingOrderDetailsAddDtoList);
    }


    @PostMapping("/queryQrCodeList")
    @Operation(summary = "供应商获取二维码接口")
    public RestResult<List<PubApiShippingOrderDetailGetVo>> queryQrCodeList(HttpServletRequest request,
                                                                            @RequestBody PubApiShippingOrderDetailQueryVo queryVo) {
        if (commonLogic.checkSign(request)) {
            return RestResult.fail("验签错误");
        }
        if (commonLogic.supplierVerify(request)){
            return RestResult.fail("供应商认证失败");
        }

        //至少有一个查询条件
        boolean check = StrUtil.isNotBlank(queryVo.getOrderNumber()) || CollUtil.isNotEmpty(queryVo.getOrderNumberList())
                || queryVo.getOrderDetailRowNo() != null
                || StrUtil.isNotBlank(queryVo.getStyleClassifyName())
                || StrUtil.isNotBlank(queryVo.getModelCode())
                || StrUtil.isNotBlank(queryVo.getArticleNo())
                || StrUtil.isNotBlank(queryVo.getDeliveryDyelot())
                || StrUtil.isNotBlank(queryVo.getMaterialCode())
                || StrUtil.isNotBlank(queryVo.getMaterialName())
                || StrUtil.isNotBlank(queryVo.getVolumeNumber());
        if (!check){
            return RestResult.fail("至少有一个查询条件");
        }

        ShippingOrderDetailsQueryDto shippingOrderDetailsQueryDto = PubApiShippingOrderDetailMapper.INSTANCE.pubApiQueryVo2Dto(queryVo);
        String appId = request.getHeader("appId");
        if (StrUtil.isNotBlank(appId)){
            shippingOrderDetailsQueryDto.setAppId(appId);
        }
        List<ShippingOrderDetailsViewDto> shippingOrderDetailsViewDtos = shippingOrderDetailsClient.queryList(shippingOrderDetailsQueryDto);
        if (CollUtil.isEmpty(shippingOrderDetailsViewDtos)) {
            return RestResult.fail("查询数据为空");
        }
        List<PubApiShippingOrderDetailGetVo> pubApiShippingOrderDetailGetVos =
                PubApiShippingOrderDetailMapper.INSTANCE.dtoList2PubApiGetList(shippingOrderDetailsViewDtos);
        return RestResult.success(pubApiShippingOrderDetailGetVos);
    }


    @PostMapping("/batchUpdateSupplierQrCode")
    @Operation(summary = "供应商回传二维码接口")
    public RestResult<String> batchUpdateSupplierQrCode(HttpServletRequest request,
                                                        @RequestBody List<PubApiSupplierQrcodePostVo> postList) {
        if (commonLogic.checkSign(request)) {
            return RestResult.fail("验签错误");
        }
        if (commonLogic.supplierVerify(request)){
            return RestResult.fail("供应商认证失败");
        }
        List<ShippingOrderDetailsAddDto> shippingOrderDetailsAddDtoList = PubApiShippingOrderDetailMapper.INSTANCE.pubApiQrCodePostList2DtoList(postList);
        String appId = request.getHeader("appId");
        if (StrUtil.isNotBlank(appId)){
            shippingOrderDetailsAddDtoList.forEach(dto -> dto.setAppId(appId));
        }
        return shippingOrderDetailsClient.batchUpdatesupplierQrCode(shippingOrderDetailsAddDtoList);
    }
}
