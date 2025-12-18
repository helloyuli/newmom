package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.math.BigDecimal;


/**
 * 工艺路线明细sap三方接口参数类
 *
 * @author zyj
 * @date 2025/07/17
 */
@Data
public class ThirdSapSyncProcessRouteItemParam {
    /**
     * 工厂code
     */
    @JSONField(name = "WERKS")
    private String werks;

    /**
     * 货号
     */
    @JSONField(name = "MATNR")
    private String matNr;

    /**
     * 工序
     */
    @JSONField(name = "VORNR")
    private String vorNr;

    /**
     * 控制码
     */
    @JSONField(name = "STEUS")
    private String streus;

    /**
     * 工作中心
     */
    @JSONField(name = "ARBPL")
    private String arbpl;

    /**
     * 标准文本码
     */
    @JSONField(name = "KTSCH")
    private String ktSch;

    /**
     * 工序描述
     */
    @JSONField(name = "LTXA1")
    private String ltxa1;

    /**
     * 外发净价
     */
    @JSONField(name = "PREIS")
    private String preis;

    /**
     * 基本数量
     */
    @JSONField(name = "BMSCH")
    private BigDecimal bmsch;

    /**
     * 标准工时
     */
    @JSONField(name = "VGW01")
    private BigDecimal vgw01;

    /**
     * 单位/分钟
     */
    @JSONField(name = "VGE01")
    private String vge01;

    /**
     * 评估工时
     */
    @JSONField(name = "VGW02")
    private BigDecimal vgw02;

    /**
     * 评估工时单位/分钟
     */
    @JSONField(name = "VGE02")
    private String vge02;

    /**
     * 计件工价
     */
    @JSONField(name = "VGW03")
    private BigDecimal vgw03;

    /**
     * 单位/块
     */
    @JSONField(name = "VGE03")
    private String vge03;

    /**
     * 制造费用
     */
    @JSONField(name = "VGW04")
    private BigDecimal vgw04;

    /**
     * 制造费用单位/块
     */
    @JSONField(name = "VGE04")
    private String vge04;

    /**
     * 外发物料组
     */
    @JSONField(name = "MATKL")
    private String matkl;

    /**
     * 外发成本要素
     */
    @JSONField(name = "SAKTO")
    private String sakto;

    /**
     * 外发供应商
     */
    @JSONField(name = "LIFNR")
    private String lifnr;
}
