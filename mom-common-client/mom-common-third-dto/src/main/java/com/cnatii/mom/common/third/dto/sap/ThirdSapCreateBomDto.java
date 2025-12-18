package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 第三个sap创建bomdto
 *
 * @author WangY
 * @date 2024/11/29
 */
@Data
public class ThirdSapCreateBomDto {

    /**
     * 行项目唯一ID
     */
    @JSONField(name = "UUID")
    private String uuid;

    /**
     * 成品物料编码
     */
    @JSONField(name = "MATNR")
    private String matnr;

    /**
     * 工厂
     */
    @JSONField(name = "WERKS")
    private String werks;

    /**
     * BOM用途
     */
    @JSONField(name = "STLAN")
    private String stlan;

    /**
     * 可选BOM（默认1）
     */
    @JSONField(name = "STLAL")
    private String stlal;

    /**
     * 项目类别（默认L）
     */
    @JSONField(name = "POSTP")
    private String postp;

    /**
     * 组件名称
     */
    @JSONField(name = "IDNRK")
    private String idnrk;

    /**
     * 排序码（部位代码）
     */
    @JSONField(name = "SORTF")
    private String sortf;

    /**
     * 标准文本1（使用部位）
     */
    @JSONField(name = "POTX1")
    private String potx1;

    /**
     * 消息类型
     */
    @JSONField(name = "TYPE")
    private String type;

    /**
     * 消息文本
     */
    @JSONField(name = "MESSAGE")
    private String message;

}
