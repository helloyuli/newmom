package com.cnatii.mom.third.entity.zzmes;

import com.baomidou.mybatisplus.annotation.*;
import com.cnatii.mom.common.core.constant.CommonConstant;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @className: DevBomItemEntity
 * @description: dev_bom_fabric[赞助面料BOM]
 * @author: ZX
 * @date: 2021/10/27
 **/
@Data
@TableName("dev_bom_item")
public class DevBomItemEntity {

    /**
     * BOM面料明细ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 外键，主表ID
     */
    @TableField("bom_id")
    private Long bomId;

    /**
     * 序号
     */
    @TableField("sort_no")
    private Integer sortNo;

    /**
     * 品牌代码
     */
    @TableField("brand_no")
    private String brandNo;

    /**
     * 品牌名称
     */
    @TableField("brand_nm")
    private String brandNm;

    /**
     * 颜色代号
     */
    @TableField("body_code")
    private String bodyCode;

    /**
     * 大类
     */
    @TableField("main_category_nm")
    private String mainCategoryNm;

    /**
     * 大类编码
     */
    @TableField("main_category_no")
    private String mainCategoryNo;

    /**
     * 中类
     */
    @TableField("medium_category_nm")
    private String mediumCategoryNm;

    /**
     * 中类编码
     */
    @TableField("medium_category_no")
    private String mediumCategoryNo;

    /**
     * 类别
     */
    @TableField("category")
    private String category;

    /**
     * 类别编码
     */
    @TableField("category_no")
    private String categoryNo;

    /**
     * 商品编号
     */
    @TableField("wares_no")
    private String waresNo;

    /**
     * SAP基础编码
     */
    @TableField("sap_basic_no")
    private String sapBasicNo;

    /**
     * 面料编码
     */
    @TableField("material_no")
    private String materialNo;

    /**
     * 面料名称
     */
    @TableField("material_nm")
    private String materialNm;

    /**
     * 特殊工艺
     */
    @TableField("top_spec")
    private String topSpec;

    /**
     * 后整理
     */
    @TableField("post_finish_nm")
    private String postFinishNm;

    /**
     * 后整理编码
     */
    @TableField("post_finish_no")
    private String postFinishNo;

    /**
     * 功能性
     */
    @TableField("fabric_func_nm")
    private String fabricFuncNm;

    /**
     * 功能性编码
     */
    @TableField("fabric_func_no")
    private String fabricFuncNo;

    /**
     * 部位/使用说明
     */
    @TableField("position")
    private String position;

    /**
     * 单耗
     */
    @TableField(value = "dosage", updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal dosage;

    /**
     * 是否通用
     */
    @TableField("is_common")
    private String isCommon;

    /**
     * 提交洗唛
     */
    @TableField("is_carelable")
    private String isCarelable;

    /**
     * 单位
     */
    @TableField("unit_nm")
    private String unitNm;

    /**
     * 单位编码
     */
    @TableField("unit_no")
    private String unitNo;

    /**
     * 幅宽
     */
    @TableField(value = "width", updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal width;

    /**
     * 克重
     */
    @TableField(value = "weight", updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal weight;

    /**
     * 单价
     */
    @TableField("unit_price")
    private BigDecimal unitPrice;

    /**
     * 定价单位
     */
    @TableField("price_unit")
    private String priceUnit;

    /**
     * 供应商
     */
    @TableField("supplier_nm")
    private String supplierNm;

    /**
     * 供应商编码
     */
    @TableField("supplier_no")
    private String supplierNo;

    /**
     * 供应商简称
     */
    @TableField("supplier_refer")
    private String supplierRefer;

    /**
     * 成分
     */
    @TableField(value = "ingredient", updateStrategy = FieldStrategy.IGNORED)
    private String ingredient;

    /**
     * 辅料同步状态：0.未同步 1.同步成功 2.同步失败
     */
    @TableField("sync_state")
    private String syncState;

    /**
     * 备注
     */
    @TableField(value = "remark", updateStrategy = FieldStrategy.IGNORED)
    private String remark;

    /**
     * 最近一次变更记录
     */
    @TableField(value = "his_remark", updateStrategy = FieldStrategy.IGNORED)
    private String hisRemark;

    /**
     * 成分变更
     */
    @TableField(value = "ingredient_remark", updateStrategy = FieldStrategy.IGNORED)
    private String ingredientRemark;

    /**
     * 幅宽变更
     */
    @TableField(value = "width_remark", updateStrategy = FieldStrategy.IGNORED)
    private String widthRemark;

    /**
     * 克重变更
     */
    @TableField(value = "weight_remark", updateStrategy = FieldStrategy.IGNORED)
    private String weightRemark;

    /**
     * 单位变更
     */
    @TableField(value = "unit_remark", updateStrategy = FieldStrategy.IGNORED)
    private String unitRemark;

    /**
     * 单价变更
     */
    @TableField(value = "unit_price_remark", updateStrategy = FieldStrategy.IGNORED)
    private String unitPriceRemark;

    /**
     * 供应商变更
     */
    @TableField(value = "supplier_remark", updateStrategy = FieldStrategy.IGNORED)
    private String supplierRemark;

    /**
     * 工厂编号
     */
    @TableField("factory_code")
    private String factoryCode;

    /**
     * 明细UUID
     */
    @TableField("bom_item_uuid")
    private String bomItemUuid;


    @TableField(value = "disabled")
    private String disabled = CommonConstant.DISABLED_NORMAL;

}