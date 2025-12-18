package com.cnatii.mom.common.third.client.fallback;

import com.cnatii.mom.common.third.client.ThirdSapClient;
import com.cnatii.mom.common.third.dto.sap.*;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * <p>
 * sap系统交互
 * </p>
 *
 * @author zhuangwj
 * @since 2023-09-27
 */
@Component
public class ThirdSapClientFallback implements ThirdSapClient {

    @Override
    public List<ThirdSapDictionaryDto> getCountry() {
        return null;
    }

    @Override
    public List<ThirdSapDictionaryDto> getSize() {
        return null;
    }

    @Override
    public List<ThirdSapDictionaryDto> getUnit() {
        return null;
    }

    @Override
    public List<ThirdSapDictionaryDto> getBrand() {
        return null;
    }

    @Override
    public List<ThirdSapDictionaryDto> getMaterialClassify() {
        return null;
    }

    @Override
    public List<ThirdSapSupplierDto> getSupplier(List<ThirdSapGetSupplierParam> paramList) {
        return null;
    }

    @Override
    public List<ThirdSapCustomDto> getCustom(List<ThirdSapGetCustomParam> paramList) {
        return null;
    }

    @Override
    public List<ThirdSapPurchaseOrderRspDto> pushSapPurchaseOrder(List<ThirdSapPurchaseOrderDto> param) {
        return null;
    }

    @Override
    public List<ThirdSapPurchaseOrderReceiptRspDto> pushSapPurchaseOrderReceipt(List<ThirdSapPurchaseOrderReceiptDto> param) {
        return null;
    }

    /**
     * 同步销售订单
     *
     * @param param 参数
     * @return {@link ThirdSapSyncOrderDto }
     */
    @Override
    public List<ThirdSapSyncOrderDto> syncOrder(List<ThirdSapSyncOrderParam> param) {
        return null;
    }

    /**
     * 创建主数据推送SAP
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapPushMaterialDto }>
     */
    @Override
    public List<ThirdSapPushMaterialDto> pushMaterial(List<ThirdSapPushMaterialParam> param) {
        return null;
    }

    /**
     * 创建bom推送SAP
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapCreateBomParam }>
     */
    @Override
    public List<ThirdSapCreateBomDto> createBom(List<ThirdSapCreateBomParam> param) {
        throw new RuntimeException();
    }

    /**
     * 推送sap工艺路线
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapSyncProcessRouteParam }>
     */
    @Override
    public List<ThirdSapProcessRouteDto> pushProcessRoute(ThirdSapSyncProcessRouteParam param) {
        throw new RuntimeException();
    }

    /**
     * 推送同安销售订单Sap
     *
     * @param param  param
     * @return {@link List }<{@link ThirdSapSyncOrderDto }>
     */
    @Override
    public List<ThirdSapSyncOrderDto> pushTaOrder(List<ThirdSapSyncTaOrderParam> param) {
        throw new RuntimeException();
    }

    @Override
    public List<ThirdSapSyncProductionOrderDto> pushTaProductionOrder(ThirdSapSyncTaProductionOrderParam param) {
        throw new RuntimeException();
    }
}
