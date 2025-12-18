package com.cnatii.mom.third.remote;

import com.cnatii.mom.common.third.dto.sap.*;
import com.cnatii.mom.third.service.SapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * EScm调度器
 *
 * @author zhuangwj
 * @date 2023/09/27
 */
@RestController
@RequestMapping("/remote/third/sap")
public class SapRemote {
    private final SapService sapService;

    @Autowired
    public SapRemote(SapService sapService) {
        this.sapService = sapService;
    }

    /**
     * 获取国家
     *
     * @return
     */
    @GetMapping("/getCountry")
    public List<ThirdSapDictionaryDto> getCountry() {
        return sapService.getCountry();
    }

    /**
     * 获取sap 服装尺码
     *
     * @return
     */
    @GetMapping("/getSize")
    public List<ThirdSapDictionaryDto> getSize() {
        return sapService.getSize();
    }

    /**
     * 获取sap 单位
     *
     * @return
     */
    @GetMapping("/getUnit")
    public List<ThirdSapDictionaryDto> getUnit() {
        return sapService.getUnit();
    }

    /**
     * 获取sap 品牌
     *
     * @return
     */
    @GetMapping("/getBrand")
    public List<ThirdSapDictionaryDto> getBrand() {
        return sapService.getBrand();
    }

//    /**
//     * 获取sap 品类 无
//     *
//     * @return
//     */
//    @GetMapping("/getStyleClassify")
//    public List<ThirdSapDictionaryDto> getStyleClassify() {
//        return sapService.getStyleClassify();
//    }

    /**
     * 获取sap 物料分类
     *
     * @return
     */
    @GetMapping("/getMaterialClassify")
    public List<ThirdSapDictionaryDto> getMaterialClassify() {
        return sapService.getMaterialClassify();
    }

    /**
     * 获取sap供应商
     *
     * @return
     */
    @PostMapping("/getSupplier")
    public List<ThirdSapSupplierDto> getSupplier(@RequestBody List<ThirdSapGetSupplierParam> paramList) {
        return sapService.getSupplier(paramList);
    }

    /**
     * 获取sap客户
     *
     * @return
     */
    @PostMapping("/getCustom")
    public List<ThirdSapCustomDto> getCustom(@RequestBody List<ThirdSapGetCustomParam> paramList) {
        return sapService.getCustom(paramList);
    }


    /**
     * 创建采购单推送SAP
     *
     * @param param 参数
     * @return {@link List }<{@link ThirdSapPurchaseOrderRspDto }>
     * @author lifuhao
     * @date 2024/06/29 19:08:58
     */
    @PostMapping("/pushSapPurchaseOrder")
    public List<ThirdSapPurchaseOrderRspDto> pushSapPurchaseOrder(@RequestBody List<ThirdSapPurchaseOrderDto> param) {
        return sapService.pushSapPurchaseOrder(param);
    }


    /**
     * 采购订单入库推送SAP
     *
     * @param param 参数
     * @return {@link List }<{@link ThirdSapPurchaseOrderRspDto }>
     * @author lifuhao
     * @date 2024/06/29 19:10:08
     */
    @PostMapping("/pushSapPurchaseOrderReceipt")
    public List<ThirdSapPurchaseOrderReceiptRspDto> pushSapPurchaseOrderReceipt(@RequestBody List<ThirdSapPurchaseOrderReceiptDto> param) {
        return sapService.pushSapPurchaseOrderReceipt(param);
    }


    /**
     * 同步销售订单
     *
     * @param param 参数
     * @return {@link ThirdSapSyncOrderDto }
     */
    @PostMapping("/syncOrder")
    public List<ThirdSapSyncOrderDto> syncOrder(@RequestBody List<ThirdSapSyncOrderParam> param) {
        return sapService.syncOrder(param);
    }


    /**
     * 创建主数据推送SAP
     * 注：仅对接了SAP并没有接入MES
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapPushMaterialDto }>
     */
    @PostMapping("/pushMaterial")
    public List<ThirdSapPushMaterialDto> pushMaterial(@RequestBody List<ThirdSapPushMaterialParam> param) {
        return sapService.pushMaterialDto(param);
    }


    /**
     * 创建bom推送SAP
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapCreateBomParam }>
     */
    @PostMapping("/createBom")
    public List<ThirdSapCreateBomDto> createBom(@RequestBody List<ThirdSapCreateBomParam> param) {
        return sapService.createBom(param);
    }

    /**
     * 推送工艺路线
     *
     * @param param 参数列表
     * @return {@link List }<{@link ThirdSapSyncProcessRouteParam }>
     */
    @PostMapping("/pushProcessRoute")
    public List<ThirdSapProcessRouteDto> pushProcessRoute(@RequestBody ThirdSapSyncProcessRouteParam param) {
        return sapService.pushProcessRoute(param);
    }

    /**
     * 推送同安销售订单Sap
     *
     * @param param 订单参数
     * @return {@link List }<{@link ThirdSapSyncTaOrderParam }>
     */
    @PostMapping("/pushTaOrder")
    public List<ThirdSapSyncOrderDto> pushTaOrder(@RequestBody List<ThirdSapSyncTaOrderParam> param) {
        return sapService.syncTaOrder(param);
    }


    /**
     * 推送同安生产订单Sap
     *
     * @param param 订单参数
     * @return {@link List }<{@link ThirdSapSyncTaOrderParam }>
     */
    @PostMapping("/pushTaProductionOrder")
    public List<ThirdSapSyncProductionOrderDto> pushTaProductionOrder(@RequestBody ThirdSapSyncTaProductionOrderParam param) {
        return sapService.pushTaProductionOrder(param);
    }


}
