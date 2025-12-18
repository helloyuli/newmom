package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 同安生产订单同步SAP三方接口参数类 - 生产订单表类型
 * 对应SAP表头/行项目中的生产订单信息
 *
 * @author zyj
 * @date 2024/06/29
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdSapSyncTaProductionOrderVBELNDto {
    /**
     * 生产订单
     * 字段名: VBELN
     * 类型: CHAR
     * 长度: 32
     * 必输: X
     * 说明: 模式 U:更新模式 I:插入模式
     */
    @JSONField(name = "VBELN")
    private String vbeln;

}
