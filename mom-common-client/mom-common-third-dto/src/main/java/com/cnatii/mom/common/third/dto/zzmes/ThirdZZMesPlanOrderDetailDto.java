package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @className: ThirdZZMesPlanOrderDetailDto
 * @description: plan_order_detail[下单明细子表]
 * @author: wang-msh
 * @date: 2021/10/09
 **/
@Data
public class ThirdZZMesPlanOrderDetailDto {

    /**
     * 主键ID
     */
    private Long id;

    /**
     * 外键，主表ID
     */
    private Long orderId;

    /**
     * 款号
     */
    private String styleNo;
    /**
     * 阶段名称
     */
    private String stageNm;

    /**
     * 品名
     */
    private String styleNm;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色编码
     */
    private String colorNo;

    /**
     * 颜色
     */
    private String colorNm;

    /**
     * 要求交期
     */
    private Long deliveryDate;

    /**
     * 单位编码
     */
    private String unitNo;

    /**
     * 单位
     */
    private String unitNm;

    /**
     * 采购订单编号
     */
    private String purOrderNo;

    /**
     * 采购订单行项目号
     */
    private String purOrderLineNo;

    /**
     * sap订单号
     */
    private String sapNo;

    /**
     * sap订单行号
     */
    private String sapItemNo;

    /**
     * 含税单价
     */
    private BigDecimal taxPrice;

    /**
     * 尺码组
     */
    private String sizeGroup;

    /**
     * 备注
     */
    private String remark;

    /**
     * sap同步时间
     */
    private Long sapSyncTime;


    private String sizeGroupNm;
    private Integer sort;

    private List<ThirdZZMesPlanOrderSizeDetailDto> sizeList;

    private Long createDatetime;
    private Long updateDatetime;
}