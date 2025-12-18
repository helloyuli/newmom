package com.cnatii.mom.third.thirdparty.sap.model;


import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * @description: 获取物料主数据-返回参数
 * @author: zhuangwj
 * @date: 2023/10/19
 */
@Data
public class SapMaterialDto {

    /**
     * 物料组
     */
    @JSONField(name = "MATKL")
    private String matkl;

    /**
     * 物料组描述
     */
    @JSONField(name = "WGBEZ60")
    private String wgbez;

    /**
     * 物料类型
     */
    @JSONField(name = "MTART")
    private String mtart;
    /**
     * 物料名称长文本
     */
    @JSONField(name = "MATNR_DES")
    private String matnrDes;
    /**
     * 物料名称英文长文本
     */
    @JSONField(name = "MATNR_DES_E")
    private String matnrDesE;

    /**
     * 物料类型描述
     */
    @JSONField(name = "MTBEZ")
    private String mtbez;


    /**
     * 物料编号
     */
    @JSONField(name = "MATNR")
    private String code;

    /**
     * 物料描述
     */
    @JSONField(name = "MAKTX")
    private String name;

    /**
     * 物料类别
     */
    @JSONField(name = "ATTYP")
    private String type;

    /**
     * 基本计量单位
     */
    @JSONField(name = "MEINS")
    private String unit;
    /**
     * 尺码
     */
    @JSONField(name = "SIZE")
    private String size;

    /**
     * 尺码描述
     */
    @JSONField(name = "SIZE_DES")
    private String sizeDes;
    /**
     * 颜色
     */
    @JSONField(name = "COLOR")
    private String color;
    /**
     * 特性值
     */
    @JSONField(name = "COLOR_DES")
    private String colorDes;
    /**
     * 销售年度
     */
    @JSONField(name = "ZSYEAR")
    private String year;
    /**
     * 季节标识
     */
    @JSONField(name = "ZSEASON")
    private String zseason;
    /**
     * 系列
     */
    @JSONField(name = "ZSERIES")
    private String zseries;
    /**
     * 性别
     */
    @JSONField(name = "ZSEX")
    private String sex;
    /**
     * PLM编码
     */
    @JSONField(name = "ZPLMID")
    private String plmId;
    /**
     * 品牌
     */
    @JSONField(name = "FASHGRD")
    private String fashgrd;

    /**
     * 使用部位
     */
    @JSONField(name = "ZSYBW")
    private String zsybw;

    /**
     * 大类
     */
    @JSONField(name = "ZCL")
    private String zcl;

    /**
     * 中类
     */
    @JSONField(name = "ZCL1")
    private String zcl1;

    /**
     * 小类
     */
    @JSONField(name = "ZCL2")
    private String zcl2;

    /**
     * 大类描述
     */
    @JSONField(name = "ZCLTX")
    private String zclTx;

    /**
     * 中类描述
     */
    @JSONField(name = "ZCL1TX")
    private String zcl1Tx;

    /**
     * 小类描述
     */
    @JSONField(name = "ZCL2TX")
    private String zcl2Tx;

    /**
     * 基础代码
     */
    @JSONField(name = "ZBASIC")
    private String basic;

    /**
     * 商品编码
     */
    @JSONField(name = "ZSPID")
    private String spid;

    /**
     * 研发季节
     */
    @JSONField(name = "FSH_MG_AT3")
    private String fshMgAt3;

    /**
     * 成分
     */
    @JSONField(name = "ZCF")
    private String cf;

    /**
     * 克重
     */
    @JSONField(name = "ZKZ")
    private String kz;

    /**
     * 门幅
     */
    @JSONField(name = "ZFK")
    private String fk;

    /**
     * 功能性描述
     */
    @JSONField(name = "ZGNTX")
    private String gnTx;

    /**
     * 功能性编号
     */
    @JSONField(name = "ZGN")
    private String gn;

    /**
     * 后整理描述
     */
    @JSONField(name = "ZHZTX")
    private String hzTX;

    /**
     * 后整理编号
     */
    @JSONField(name = "ZHZ")
    private String hz;

    /**
     * 拉链开闭尾
     */
    @JSONField(name = "ZZIP")
    private String zip;

    /**
     * 拉链/链带型号
     */
    @JSONField(name = "ZSIZE")
    private String zsize;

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
     * 烫缩
     */
    @JSONField(name = "ZSL")
    private String zsl;

    /**
     * plm物料编码
     */
    @JSONField(name = "ZPLMID")
    private String zplmId;
    /**
     * ESCM物料编码
     */
    @JSONField(name = "BISMT")
    private String bismt;
}
