package com.cnatii.mom.common.third.dto.sap;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 主数据创建推送SAP参数对象
 *
 * @author WangY
 * @date 2024/11/29
 */
@Data
public class ThirdSapPushMaterialParam {

    /**
     * ESCM行项目唯一ID
     */
    @JSONField(name = "UUID")
    private String uuid;

    /**
     * 款号
     */
    @JSONField(name = "FSH_MG_AT1")
    private String fshMgAt1;

    /**
     * 物料编号
     */
    @JSONField(name = "MATNR")
    private String matnr;

    /**
     * 物料描述全称
     */
    @JSONField(name = "MAKTX")
    private String maktx;

    /**
     * 基本单位
     */
    @JSONField(name = "MEINS")
    private String meins;

    /**
     * 度量单位文本
     */
    @JSONField(name = "MSEHL")
    private String msehl;

    /**
     * 其他单位
     */
    @JSONField(name = "VRKME")
    private String vrkme;

    /**
     * 转换为基本计量单位的分母
     */
    @JSONField(name = "UMREN")
    private String umren;

    /**
     * 基本计量单位转换分子
     */
    @JSONField(name = "UMREZ")
    private String umrez;

    /**
     * 物料类型
     */
    @JSONField(name = "MTART")
    private String mtart;

    /**
     * 物料类型描述
     */
    @JSONField(name = "MTBEZ")
    private String mtbez;

    /**
     * 物料组
     */
    @JSONField(name = "MATKL")
    private String matkl;

    /**
     * 物料组描述
     */
    @JSONField(name = "WGBEZ")
    private String wgbez;

    /**
     * 旧物料号
     */
    @JSONField(name = "BISMT")
    private String bismt;
    /**
     * PLM 编码
     */
    @JSONField(name = "ZPLMID")
    private String zplmid;
    /**
     * 使用部位
     */
    @JSONField(name = "ZID")
    private String zid;
    /**
     * 商标
     */
    @JSONField(name = "BRAND_ID")
    private String brandId;
    /**
     * Fashion 信息字段: 3
     */
    @JSONField(name = "FSH_MG_AT3")
    private String fshMgAt3;
    /**
     * 面辅料颜色
     */
    @JSONField(name = "ZCOLOR")
    private String zcolor;
    /**
     * 物料编号
     */
    @JSONField(name = "ZSPID")
    private String zspid;
    /**
     * 物料编号
     */
    @JSONField(name = "ZBASIC")
    private String zbasic;
    /**
     * 物料组
     */
    @JSONField(name = "ZCL2")
    private String zcl2;
    /**
     * 物料组描述
     */
    @JSONField(name = "ZCL2TX")
    private String zcl2tx;
    /**
     * 功能性编号
     */
    @JSONField(name = "ZGN")
    private String zgn;

    /**
     * 功能性描述
     */
    @JSONField(name = "ZGNTX")
    private String zgntx;

    /**
     * 后整理编号
     */
    @JSONField(name = "ZHZ")
    private String zhz;

    /**
     * 后整理描述
     */
    @JSONField(name = "ZHZTX")
    private String zhztx;

    /**
     * 辅料材质
     */
    @JSONField(name = "ZCZ")
    private String zcz;

    /**
     * 规格
     */
    @JSONField(name = "ZGG")
    private String zgg;
    /**
     * 拉链开闭尾
     */
    @JSONField(name = "ZZIP")
    private String zzip;
    /**
     * 尺码
     */
    @JSONField(name = "ZSIZE")
    private String zsize;
    /**
     * BOM 配码范围
     */
    @JSONField(name = "ZPSIZE")
    private String zpsize;
    /**
     * 克重
     */
    @JSONField(name = "ZKZ")
    private String zkz;
    /**
     * 成分
     */
    @JSONField(name = "ZCF")
    private String zcf;
    /**
     * 纱支
     */
    @JSONField(name = "ZSZ")
    private String zsz;
    /**
     * 密度
     */
    @JSONField(name = "ZMD")
    private String zmd;
    /**
     * 幅宽
     */
    @JSONField(name = "ZFK")
    private String zfk;
    /**
     * 水洗缩率直向
     */
    @JSONField(name = "ZSL")
    private String zsl;
    /**
     * 计划价格 1
     */
    @JSONField(name = "ZPLP1")
    private String zplp1;
    /**
     * 其他单位 C
     */
    @JSONField(name = "VRKME2")
    private String vrkme2;
    /**
     * 转换为基本计量单位的分母
     */
    @JSONField(name = "UMREN2")
    private String umren2;
    /**
     * 基本计量单位转换分子
     */
    @JSONField(name = "UMREZ2")
    private String umrez2;
    /**
     * 其他单位 C
     */
    @JSONField(name = "VRKME3")
    private String vrkme3;

    /**
     * 转换为基本计量单位的分母
     */
    @JSONField(name = "UMREN3")
    private String umren3;

    /**
     * 基本计量单位转换分子
     */
    @JSONField(name = "UMREZ3")
    private String umrez3;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER1")
    private String buffer1;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER2")
    private String buffer2;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER3")
    private String buffer3;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER4")
    private String buffer4;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER5")
    private String buffer5;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER6")
    private String buffer6;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER7")
    private String buffer7;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER8")
    private String buffer8;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER9")
    private String buffer9;

    /**
     * 长度 1 中的哑元函数
     */
    @JSONField(name = "BUFFER10")
    private String buffer10;
}
