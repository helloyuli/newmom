package com.cnatii.mom.common.third.client;

import com.cnatii.mom.common.third.client.config.CustomErrorDecoder;
import com.cnatii.mom.common.third.client.fallback.ThirdSapClientFallback;
import com.cnatii.mom.common.third.dto.sap.*;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * <p>
 * sap系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@FeignClient(configuration = CustomErrorDecoder.class, value = "${application.third.name}", path = "/remote/third/sap", contextId = "ThirdSapClient", fallback = ThirdSapClientFallback.class)
public interface ThirdSapClient {

    /**
     * 获取国家
     *
     * @return
     */
    @GetMapping("/getCountry")
    List<ThirdSapDictionaryDto> getCountry();

    /**
     * 获取sap 服装尺码
     *
     * @return
     */
    @GetMapping("/getSize")
    List<ThirdSapDictionaryDto> getSize();

    /**
     * 获取sap 单位
     *
     * @return
     */
    @GetMapping("/getUnit")
    List<ThirdSapDictionaryDto> getUnit();

    /**
     * 获取sap 品牌
     *
     * @return
     */
    @GetMapping("/getBrand")
    List<ThirdSapDictionaryDto> getBrand();

    /**
     * 获取sap 物料分类
     *
     * @return
     */
    @GetMapping("/getMaterialClassify")
    List<ThirdSapDictionaryDto> getMaterialClassify();

    /**
     * 获取sap供应商
     *
     * @return
     */
    @PostMapping("/getSupplier")
    List<ThirdSapSupplierDto> getSupplier(@RequestBody List<ThirdSapGetSupplierParam> paramList);

    /**
     * 获取sap客户
     *
     * @return
     */
    @PostMapping("/getCustom")
    List<ThirdSapCustomDto> getCustom(@RequestBody List<ThirdSapGetCustomParam> paramList);


    /**
     * 创建采购单推送SAP
     */
    @PostMapping("/pushSapPurchaseOrder")
    List<ThirdSapPurchaseOrderRspDto> pushSapPurchaseOrder(@RequestBody List<ThirdSapPurchaseOrderDto> param);


    /**
     * 采购订单入库推送SAP
     */
    @PostMapping("/pushSapPurchaseOrderReceipt")
    List<ThirdSapPurchaseOrderReceiptRspDto> pushSapPurchaseOrderReceipt(@RequestBody List<ThirdSapPurchaseOrderReceiptDto> param);


    /**
     * 同步销售订单
     *
     * @param param 参数
     * @return {@link ThirdSapSyncOrderDto }
     */
    @PostMapping("/syncOrder")
    List<ThirdSapSyncOrderDto> syncOrder(@RequestBody List<ThirdSapSyncOrderParam> param);


    /**
     * 创建主数据推送SAP
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapPushMaterialDto }>
     */
    @PostMapping("/pushMaterial")
    List<ThirdSapPushMaterialDto> pushMaterial(@RequestBody List<ThirdSapPushMaterialParam> param);

    /**
     * 创建bom推送SAP
     *
     * @param paramList param
     * @return {@link List }<{@link ThirdSapCreateBomParam }>
     */
    @PostMapping("/createBom")
    List<ThirdSapCreateBomDto> createBom(@RequestBody List<ThirdSapCreateBomParam> paramList);

    /**
     * 推送sap工艺路线
     *
     * @param param  param
     * @return {@link List }<{@link ThirdSapSyncProcessRouteParam }>
     */
    @PostMapping("/pushProcessRoute")
    List<ThirdSapProcessRouteDto> pushProcessRoute(@RequestBody ThirdSapSyncProcessRouteParam param);


    /**
     * 推送同安销售订单Sap
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapSyncOrderDto }>
     */
    @PostMapping("/pushTaOrder")
    List<ThirdSapSyncOrderDto> pushTaOrder(@RequestBody List<ThirdSapSyncTaOrderParam> param);


    /**
     * 推送同安生产订单Sap
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapSyncOrderDto }>
     */
    @PostMapping("/pushTaProductionOrder")
    List<ThirdSapSyncProductionOrderDto> pushTaProductionOrder(@RequestBody ThirdSapSyncTaProductionOrderParam param);
}
