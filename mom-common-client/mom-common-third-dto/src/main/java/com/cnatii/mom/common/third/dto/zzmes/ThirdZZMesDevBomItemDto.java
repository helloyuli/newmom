package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @className: DevBomItemEntity
 * @description: dev_bom_fabric[赞助面料BOM]
 * @author: ZX
 * @date: 2021/10/27
 **/
@Data
public class ThirdZZMesDevBomItemDto {

    /**
     * BOM面料明细ID
     */
    private Long id;

    /**
     * 外键，主表ID
     */
    private Long bomId;

    /**
     * 序号
     */
    private Integer sortNo;

    /**
     * 品牌代码
     */
    private String brandNo;

    /**
     * 品牌名称
     */
    private String brandNm;

    /**
     * 颜色代号
     */
    private String bodyCode;

    /**
     * 大类
     */
    private String mainCategoryNm;

    /**
     * 大类编码
     */
    private String mainCategoryNo;

    /**
     * 中类
     */
    private String mediumCategoryNm;

    /**
     * 中类编码
     */
    private String mediumCategoryNo;

    /**
     * 类别
     */
    private String category;

    /**
     * 类别编码
     */
    private String categoryNo;

    /**
     * 商品编号
     */
    private String waresNo;

    /**
     * SAP基础编码
     */
    private String sapBasicNo;

    /**
     * 面料编码
     */
    private String materialNo;

    /**
     * 面料名称
     */
    private String materialNm;

    /**
     * 特殊工艺
     */
    private String topSpec;

    /**
     * 后整理
     */
    private String postFinishNm;

    /**
     * 后整理编码
     */
    private String postFinishNo;

    /**
     * 功能性
     */
    private String fabricFuncNm;

    /**
     * 功能性编码
     */
    private String fabricFuncNo;

    /**
     * 部位/使用说明
     */
    private String position;

    /**
     * 单耗
     */
    private BigDecimal dosage;

    /**
     * 是否通用
     */
    private String isCommon;

    /**
     * 提交洗唛
     */
    private String isCarelable;

    /**
     * 单位
     */
    private String unitNm;

    /**
     * 单位编码
     */
    private String unitNo;

    /**
     * 幅宽
     */
    private BigDecimal width;

    /**
     * 克重
     */
    private BigDecimal weight;

    /**
     * 单价
     */
    private BigDecimal unitPrice;

    /**
     * 定价单位
     */
    private String priceUnit;

    /**
     * 供应商
     */
    private String supplierNm;

    /**
     * 供应商编码
     */
    private String supplierNo;

    /**
     * 供应商简称
     */
    private String supplierRefer;

    /**
     * 成分
     */
    private String ingredient;

    /**
     * 辅料同步状态：0.未同步 1.同步成功 2.同步失败
     */
    private String syncState;

    /**
     * 备注
     */
    private String remark;

    /**
     * 明细UUID
     */
    private String bomItemUuid;
    /**
     *
     */
    private List<ThirdZZMesDevBomItemColorDto> itemColorList;

}