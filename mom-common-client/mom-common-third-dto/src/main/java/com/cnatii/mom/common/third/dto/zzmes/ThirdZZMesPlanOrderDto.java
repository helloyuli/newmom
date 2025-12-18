package com.cnatii.mom.common.third.dto.zzmes;

import lombok.Data;

import java.util.List;

/**
 * @className: ThirdZZMesPlanOrderDto
 * @description: plan_order[下单明细主表]
 * @author: wang-msh
 * @date: 2021/10/09
 **/
@Data
public class ThirdZZMesPlanOrderDto {
    /**
     * 主键ID
     */
    private Long id;
    /**
     * 系列号
     */
    private String seriesNo;

    /**
     * 系列名称
     */
    private String seriesNm;

    /**
     * 销售组织
     */
    private String saleOrg;

    /**
     * 客户ID
     */
    private Long customerId;

    /**
     * 国家代码
     */
    private String countryCode;

    /**
     * 货币代码
     */
    private String currencyCode;

    /**
     * 下单日期
     */
    private Long orderDate;

    /**
     * 是否国旗特许:1：是 0：否
     */
    private String isFlag;

    /**
     * 订单属性
     */
    private String orderProperty;
    /**
     * 订单属性
     */
    private String orderPropertyName;

    /**
     * 订单阶段:1：初订单 2：预下单 3：正式订单
     */
    private String orderStage;

    /**
     * 合同号
     */
    private String contractNo;

    /**
     * 结案状态：0：未结案1：已结案
     */
    private String caseStatus;

    /**
     * 结案时间
     */
    private Long caseDate;

    /**
     * 审核状态：0：未审核 1：已审核
     */
    private String aduitStatus;

    /**
     * 审核时间
     */
    private Long aduitDate;

    /**
     * sap同步时间
     */
    private Long sapSyncTime;

    /**
     * sap同步状态
     */
    private String sapStatus;

    /**
     * 客户参考
     */
    private String customerRefer;

    /**
     * 项目阶段
     */
    private String yearQuarter;
    /**
     * 客户
     */
    private String customerNo;
    /**
     * 客户
     */
    private String customerNm;
    /**
     * 详情列表
     */
    private List<ThirdZZMesPlanOrderDetailDto> detailList;

    private Long createDatetime;
    private Long updateDatetime;






    /**
     * 款号
     */
    private String styleNo;

    /**
     * sap订单号
     */
    private String sapNo;
    /**
     * 季度
     */
    private String quarter;
    /**
     * 阶段名称
     */
    private String stageNm;
    /**
     * 订单批次
     */
    private String orderBatch;
    /**
     * 下单数量
     */
    private Integer totalQuantity;
}