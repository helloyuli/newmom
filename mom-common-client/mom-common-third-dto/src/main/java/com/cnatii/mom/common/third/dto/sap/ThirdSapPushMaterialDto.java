package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 主数据创建推送SAP返回对象
 *
 * @author WangY
 * @date 2024/11/29
 */
@Data
public class ThirdSapPushMaterialDto {
    /**
     * ESCM行项目唯一ID
     */
    @JSONField(name = "UUID")
    private String uuid;

    /**
     * 物料编号
     */
    @JSONField(name = "MATNR")
    private String matnr;

    /**
     * 面辅料颜色
     */
    @JSONField(name = "ZCOLOR")
    private String zcolor;

    /**
     * BOM配码范围
     */
    @JSONField(name = "ZPSIZE")
    private String zpsize;

    /**
     * 物料编号
     */
    @JSONField(name = "MATNRSAP")
    private String matnrsap;

    /**
     * 消息状态 - S002成功，S003失败
     */
    @JSONField(name = "TYPE")
    private String type;

    /**
     * 消息文本
     */
    @JSONField(name = "MESSAGE")
    private String message;
}
