package com.cnatii.mom.third.service;

import com.cnatii.mom.common.core.constant.GlobalConstants;
import com.cnatii.mom.common.third.dto.sap.*;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
public interface SapService {
    /**
     * 获取sap 国家数据
     * @return
     */
    List<ThirdSapDictionaryDto> getCountry();
    /**
     * 获取sap 服装尺码
     * @return
     */
    List<ThirdSapDictionaryDto> getSize();
    /**
     * 获取sap 单位
     * @return
     */
    List<ThirdSapDictionaryDto> getUnit();
    /**
     * 获取sap 品牌
     * @return
     */
    List<ThirdSapDictionaryDto> getBrand();
    /**
     * 获取sap 物料分类
     * @return
     */
    List<ThirdSapDictionaryDto> getMaterialClassify();
    /**
     * 获取sap 系列
     * @return
     */
    void syncSeries();

    /**
     * 获取供应商
     * @param paramList
     * @return
     */
    List<ThirdSapSupplierDto> getSupplier(List<ThirdSapGetSupplierParam> paramList);
    /**
     * 获取客户
     * @param paramList
     * @return
     */
    List<ThirdSapCustomDto> getCustom(List<ThirdSapGetCustomParam> paramList);

    /**
     * 获取物料信息
     * @param param
     * @return
     */
    void syncMaterial(@RequestHeader(GlobalConstants.JOB_TENANT_ID) String jobTenantId,ThirdSapGetMaterialParam param);

    /**
     * 推送sap采购订单
     *
     * @param param 参数
     * @return {@link List }<{@link ThirdSapPurchaseOrderRspDto }>
     * @author lifuhao
     * @date 2024/06/29 16:19:11
     */
    List<ThirdSapPurchaseOrderRspDto> pushSapPurchaseOrder(List<ThirdSapPurchaseOrderDto> param);

    /**
     * 推送sap采购订单收据
     *
     * @param param 参数
     * @return {@link List }<{@link ThirdSapPurchaseOrderReceiptRspDto }>
     * @author lifuhao
     * @date 2024/06/29 19:11:14
     */
    List<ThirdSapPurchaseOrderReceiptRspDto> pushSapPurchaseOrderReceipt(List<ThirdSapPurchaseOrderReceiptDto> param);


    /**
     * 同步顺序
     *
     * @param param 参数
     * @return {@link ThirdSapSyncOrderDto }
     */
    List<ThirdSapSyncOrderDto> syncOrder(List<ThirdSapSyncOrderParam> param);


    /**
     * 创建主数据推送SAP
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapPushMaterialDto }>
     */
    List<ThirdSapPushMaterialDto> pushMaterialDto(List<ThirdSapPushMaterialParam> param);


    /**
     * 创建bom推送SAP
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapCreateBomParam }>
     */
    List<ThirdSapCreateBomDto> createBom(List<ThirdSapCreateBomParam> param);

    /**
     * 推送SAP工艺路线
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapSyncProcessRouteParam }>
     */
    List<ThirdSapProcessRouteDto> pushProcessRoute(ThirdSapSyncProcessRouteParam param);

    /**
     * 推送同安销售订单Sap
     *
     * @param param  param
     * @return {@link List }<{@link ThirdSapSyncTaOrderParam }>
     */
    List<ThirdSapSyncOrderDto> syncTaOrder(List<ThirdSapSyncTaOrderParam> param);

    /**
     * 推送同安生产订单Sap
     *
     * @param param param
     * @return {@link List }<{@link ThirdSapSyncProductionOrderDto }>
     */
    List<ThirdSapSyncProductionOrderDto> pushTaProductionOrder(ThirdSapSyncTaProductionOrderParam param);
}
