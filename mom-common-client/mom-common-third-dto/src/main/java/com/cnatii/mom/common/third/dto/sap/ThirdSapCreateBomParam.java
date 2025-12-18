package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * BOM创建对接SAP 参数
 *
 * @author WangY
 * @date 2024/11/29
 */
@Data
public class ThirdSapCreateBomParam {

    /**
     * uuid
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
     * 扩展码（默认为空）
     */
    @JSONField(name = "VRKME")
    private String vrkme;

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
     * 基础数量
     */
    @JSONField(name = "BMENG")
    private String bmeng;

    /**
     * 行项目（默认为空）
     */
    @JSONField(name = "POSNR")
    private String posnr;

    /**
     * 项目类别（默认L）
     */
    @JSONField(name = "POSTP")
    private String postp;

    /**
     * 组件（SAP编码）
     */
    @JSONField(name = "IDNRK")
    private String idnrk;

    /**
     * 成品尺码
     */
    @JSONField(name = "SIZE1")
    private String size1;

    /**
     * 组件尺码
     */
    @JSONField(name = "SIZE2")
    private String size2;

    /**
     * 单耗（单件用量）
     */
    @JSONField(name = "MENGE")
    private String menge;

    /**
     * 单位
     */
    @JSONField(name = "MEINS")
    private String meins;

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
     * 标准文本2（备注）
     */
    @JSONField(name = "POTX2")
    private String potx2;

    /**
     * BOM版本描述
     */
    @JSONField(name = "STKTX")
    private String stktx;


    /**
     * 颜色
     */
    @JSONField(name = "ZCOLOR")
    private String zcolor;

    /**
     * 款号
     */
    @JSONField(name = "ZDESIGNNUM")
    private String zdesignnum;

    /**
     * 物料分类
     */
    @JSONField(name = "ZWLFL")
    private String zwlfl;

    /**
     * ESCM材料编码
     */
    @JSONField(name = "BISMT")
    private String bismt;

    /**
     * 材料名称
     */
    @JSONField(name = "MAKTX")
    private String maktx;

    /**
     * 功能性
     */
    @JSONField(name = "ZGNTX")
    private String zgntx;

    /**
     * 后整理
     */
    @JSONField(name = "ZHZTX")
    private String zhztx;

    /**
     * 幅宽(米)
     */
    @JSONField(name = "ZFK")
    private String zfk;

    /**
     * 幅宽(英寸)
     */
    @JSONField(name = "ZFKIN")
    private String zfkIn;

    /**
     * 克重
     */
    @JSONField(name = "ZGWBC")
    private String zgwbc;

    /**
     * 洗唛类型
     */
    @JSONField(name = "ZXMLX")
    private String zxmlx;

    /**
     * 洗唛标准
     */
    @JSONField(name = "ZXMBZ")
    private String zxmbz;

    /**
     * 辅料批色信息
     */
    @JSONField(name = "ZDSBZ")
    private String zdsbz;

    /**
     * 顺/撞色
     */
    @JSONField(name = "ZSZS")
    private String zszs;

    /**
     * 辅料配码备注
     */
    @JSONField(name = "ZFLBZ")
    private String zflbz;

    /**
     * 创建日期
     */
    @JSONField(name = "UDATE")
    private String udate;

    /**
     * 创建时间
     */
    @JSONField(name = "UTIME")
    private String utime;

    /**
     * 供应商
     */
    @JSONField(name = "LIFNR")
    private String lifnr;

    @JSONField(name = "NAME1")
    private String name1;

    @JSONField(name = "KONWA")
    private String konwa;

    @JSONField(name = "BRTWR")
    private String brtwr;

    @JSONField(name = "BUFFER1")
    private String buffer1;
    @JSONField(name = "BUFFER2")
    private String buffer2;
    @JSONField(name = "BUFFER3")
    private String buffer3;
    @JSONField(name = "BUFFER4")
    private String buffer4;
    @JSONField(name = "BUFFER5")
    private String buffer5;
    @JSONField(name = "BUFFER6")
    private String buffer6;
    @JSONField(name = "BUFFER7")
    private String buffer7;
    @JSONField(name = "BUFFER8")
    private String buffer8;
    @JSONField(name = "BUFFER9")
    private String buffer9;
    @JSONField(name = "BUFFER10")
    private String buffer10;
}
