package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 同安生产订单同步SAP三方接口参数类 - 加码表类型
 * 对应SAP加码行中的生产订单、尺码、数量信息
 *
 * @author zyj
 * @date 2024/06/29
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdSapSyncTaProductionOrderADDMENGEDto {

    /**
     * 生产订单
     * 字段名: VBELN
     * 类型: CHAR
     * 长度: 10
     * 小数: 0
     * 说明: 加码行中的生产订单号
     */
    @JSONField(name = "VBELN")
    private String vbeln;

    /**
     * 尺码
     * 字段名: SIZE
     * 类型: CHAR
     * 长度: 30
     * 小数: 0
     * 说明: 加码行中的尺码信息
     */
    @JSONField(name = "SIZE")
    private String size;

    /**
     * 数量
     * 字段名: MENGE
     * 类型: QUAN
     * 长度: 13
     * 小数: 3
     * 说明: 加码行中的数量
     */
    @JSONField(name = "MENGE")
    private String menge;

}
