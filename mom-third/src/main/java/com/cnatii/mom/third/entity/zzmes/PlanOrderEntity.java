package com.cnatii.mom.third.entity.zzmes;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

/**
 * @className: PlanOrderEntity
 * @description: plan_order[下单明细主表]
 * @author: wang-msh
 * @date: 2021/10/09
 **/
@Data
@TableName("plan_order")
public class PlanOrderEntity {

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 系列号
     */
    @TableField("series_no")
    private String seriesNo;

    /**
     * 系列名称
     */
    @TableField("series_nm")
    private String seriesNm;

    /**
     * 销售组织
     */
    @TableField("sale_org")
    private String saleOrg;

    /**
     * 客户ID
     */
    @TableField("customer_id")
    private Long customerId;

    /**
     * 国家代码
     */
    @TableField("country_code")
    private String countryCode;

    /**
     * 货币代码
     */
    @TableField("currency_code")
    private String currencyCode;

    /**
     * 制表人ID
     */
    @TableField("lister_id")
    private Long listerId;

    /**
     * 下单日期
     */
    @TableField("order_date")
    private Long orderDate;

    /**
     * 是否国旗特许:1：是 0：否
     */
    @TableField("is_flag")
    private String isFlag;

    /**
     * 订单属性
     */
    @TableField("order_property")
    private String orderProperty;

    /**
     * 订单阶段:1：初订单 2：预下单 3：正式订单
     */
    @TableField("order_stage")
    private String orderStage;

    /**
     * 合同号
     */
    @TableField("contract_no")
    private String contractNo;

    /**
     * 结案状态：0：未结案1：已结案
     */
    @TableField("case_status")
    private String caseStatus;

    /**
     * 结案人ID
     */
    @TableField("case_id")
    private Long caseId;

    /**
     * 结案时间
     */
    @TableField("case_date")
    private Long caseDate;

    /**
     * 审核状态：0：未审核 1：已审核
     */
    @TableField("aduit_status")
    private String aduitStatus;

    /**
     * 审核人ID
     */
    @TableField("aduit_id")
    private Long aduitId;

    /**
     * 审核时间
     */
    @TableField("aduit_date")
    private Long aduitDate;

    /**
     * sap同步时间
     */
    @TableField("sap_sync_time")
    private Long sapSyncTime;

    /**
     * sap同步状态
     */
    @TableField("sap_status")
    private String sapStatus;

    /**
     * 备注
     */
    @TableField("remark")
    private String remark;

    /**
     * 工厂编号
     */
    @TableField("factory_code")
    private String factoryCode;

    @TableField("customer_refer")
    private String customerRefer;

    @TableField("year_quarter")
    private String yearQuarter;
    @TableField(value = "disabled")
    private String disabled = "0";

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "create_datetime")
    private Long createDatetime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @TableField(value = "update_datetime")
    private Long updateDatetime;

}