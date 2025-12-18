package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 缝制报工用户特殊工时表
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SeamingReportUserSummaryHoursWages extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式id
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;


    /**
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 缝制报工用户汇总主键
     */
    private String seamingReportUserSummaryId;


    /**
     * 工时类型(1:协助|2-异常)
     */
    private Integer wagesType;


    /**
     * 协助人
     */
    private String assistUserId;


    /**
     * 协助人name
     */
    private String assistUserName;


    /**
     * 异常类型问题code
     */
    private String problemTypeCode;


    /**
     * 异常类型问题name
     */
    private String problemTypeName;


    /**
     * 工时
     */
    private BigDecimal hours;


    /**
     * 工价
     */
    private BigDecimal wages;

    /**
     * 目标用户ID
     */
    private String targetUserId;

    /**
     * 目标用户名称
     */
    private String targetUserName;

    
    /**
     * 删除标识
     */
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
