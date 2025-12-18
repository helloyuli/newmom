package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 同安生产订单同步SAP三方接口参数类
 *
 * @author zyj
 * @date 2024/06/29
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ThirdSapSyncTaProductionOrderParam {

    /**
     * 生产订单 - 表类型
     * 字段名: VBELN
     * 类型: CHAR
     * 长度: 32
     * 必输: X
     */
    @JSONField(name = "VBELN")
    private List<ThirdSapSyncTaProductionOrderVBELNDto> vbeln;

    /**
     * 加码抬头 - 表类型
     * 字段名: ADD_MENGE
     * 包含: 生产订单、尺码、数量信息
     */
    @JSONField(name = "ADD_MENGE")
    private List<ThirdSapSyncTaProductionOrderADDMENGEDto> addMenge;

    /**
     * 订单更新抬头 - 表类型
     * 字段名: AUFNR
     * 包含: 主生产订单编号、货号、尺码、数量信息
     */
    @JSONField(name = "AUFNR")
    private List<ThirdSapSyncTaProductionOrderAUFNRDto> aufnr;

    /**
     * 季度 对应MOM的款式里的季度字段
     * 字段名: FSH_MG_AT3
     * 类型: CHAR
     * 长度: 6
     * 必输: X
     */
    @JSONField(name = "FSH_MG_AT3")
    private String fshMgAt3;

    /**
     * 工厂 根据MOM的租户号
     * 字段名: WERKS
     * 类型: CHAR
     * 长度: 4
     * 必输: X
     * 1601: 厦门安踏体育用品有限公司（赞助）
     * 1C01: 厦门安踏实业有限公司
     */
    @JSONField(name = "WERKS")
    private String werks;

    /**
     * 阶段/项目 ： MOM对应款式来源 如果是赞助，则取款式的系列名称
     * 字段名: ZSTAGE
     * 类型: CHAR
     * 长度: 100
     * 说明: 赞助专用，填系列
     */
    @JSONField(name = "ZSTAGE")
    private String zstage;

    /**
     * 单字符标记
     * 字段名: TYPE_R
     * 类型: CHAR
     * 长度: 1
     * 必输: X
     * 1: 创建
     * 2: 修改
     * 3: 删除
     */
    @JSONField(name = "TYPE_R")
    private String typeR;

    /**
     * 单字符标记
     * 字段名: ZZ
     * 类型: CHAR
     * 长度: 1
     * 说明: 赞助标识：X
     */
    @JSONField(name = "ZZ")
    private String zz;

}
