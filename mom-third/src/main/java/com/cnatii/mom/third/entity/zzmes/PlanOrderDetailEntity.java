package com.cnatii.mom.third.entity.zzmes;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @className: PlanOrderDetailEntity
 * @description: plan_order_detail[下单明细子表]
 * @author: wang-msh
 * @date: 2021/10/09
 **/
@Data
@TableName("plan_order_detail")
public class PlanOrderDetailEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 外键，主表ID
     */
    @TableField("order_id")
    private Long orderId;

    /**
     * 款号
     */
    @TableField("style_no")
    private String styleNo;

    /**
     * 品名
     */
    @TableField("style_nm")
    private String styleNm;

    /**
     * 货号
     */
    @TableField("article_no")
    private String articleNo;

    /**
     * 颜色编码
     */
    @TableField("color_no")
    private String colorNo;

    /**
     * 颜色
     */
    @TableField("color_nm")
    private String colorNm;

    /**
     * 要求交期
     */
    @TableField("delivery_date")
    private Long deliveryDate;

    /**
     * 单位编码
     */
    @TableField("unit_no")
    private String unitNo;

    /**
     * 单位
     */
    @TableField("unit_nm")
    private String unitNm;

    /**
     * 采购订单编号
     */
    @TableField("pur_order_no")
    private String purOrderNo;

    /**
     * 采购订单行项目号
     */
    @TableField("pur_order_line_no")
    private String purOrderLineNo;

    /**
     * sap订单号
     */
    @TableField("sap_no")
    private String sapNo;

    /**
     * sap订单行号
     */
    @TableField("sap_item_no")
    private String sapItemNo;

    /**
     * 含税单价
     */
    @TableField(value = "tax_price", updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal taxPrice;

    /**
     * 尺码组
     */
    @TableField("size_group")
    private String sizeGroup;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * sap同步时间
     */
    @TableField("sap_sync_time")
    private Long sapSyncTime;

    @TableField(value = "sort", updateStrategy = FieldStrategy.NEVER)
    private Integer sort;


    @TableField(exist = false)
    private String sizeGroupNm;
    @TableField(exist = false)
    private String stageNo;
    @TableField(exist = false)
    private String stageNm;
}