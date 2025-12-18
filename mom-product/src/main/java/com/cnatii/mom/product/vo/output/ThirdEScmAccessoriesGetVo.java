package com.cnatii.mom.product.vo.output;

import com.alibaba.fastjson.annotation.JSONField;
import lombok.Data;

/**
 * 第三款escm配件获得vo
 *
 * @author WangY
 * @date 2024/08/02
 */
@Data
public class ThirdEScmAccessoriesGetVo {
    /**
     * 产前款号
     */
    private String preStyleNo;
    /**
     * 行号
     */
    private String rowid;
    /**
     * 产前货号序号
     */
    private String preStyleNum;
    /**
     * 季节
     */
    private String preSeason;
    /**
     * 阶段
     */
    private String stage;
    /**
     * 品名
     */
    private String productName;
    /**
     * 系列
     */
    private String series;
    /**
     * 开发成衣厂
     */
    private String devFactory;
    /**
     * 大货成衣厂
     */
    private String larFactory;
    /**
     * 产前货号(组合)
     */
    private String preStyleNoNum;
    /**
     * 产前辅料编号
     */
    private String accNo;
    /**
     * 产前辅料名称
     */
    private String accName;
    /**
     * 辅料产前颜色
     */
    private String preColor;
    /**
     * 采购料率
     */
    private String purWaiMaterial;
    /**
     * 报价料率
     */
    private String quoWaiMaterial;

    /**
     * 数据行号，无实际意义
     * */
    private Integer rowNo;


    /**
     * 供应商简称
     */
    private String lSupplier;

    /**
     * 单价
     */
    private String priceX;

    /**
     * 部位名称
     */
    private String partName;

    /**
     * 部位代码
     */
    private String partNo;
}
