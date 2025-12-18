package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 同安生产订单同步SAP三方接口参数类 - 订单更新表类型
 * 对应SAP订单更新行中的主生产订单、货号、尺码、数量信息
 *
 * @author zyj
 * @date 2024/06/29
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdSapSyncTaProductionOrderAUFNRDto {

    /**
     * 主生产订单编号
     * 字段名: FSH_MPROD_ORD
     * 类型: CHAR
     * 长度: 12
     * 小数: 0
     * 必输: 订单更新必填
     * 说明: 主生产订单编号，订单更新时必填
     */
    @JSONField(name = "FSH_MPROD_ORD")
    private String fshMprodOrd;

    /**
     * 货号
     * 字段名: MATNR
     * 类型: CHAR
     * 长度: 40
     * 小数: 0
     * 说明: 物料货号
     */
    @JSONField(name = "matnr")
    private String matnr;

    /**
     * 尺码
     * 字段名: SIZE
     * 类型: CHAR
     * 长度: 30
     * 小数: 0
     * 说明: 订单更新行中的尺码信息
     */
    @JSONField(name = "SIZE")
    private String size;

    /**
     * 数量
     * 字段名: MENGE
     * 类型: QUAN
     * 长度: 13
     * 小数: 3
     * 说明: 订单更新行中的数量
     */
    @JSONField(name = "MENGE")
    private String menge;

}
