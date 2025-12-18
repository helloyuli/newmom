package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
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
 * 配套报工审核表
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ReportRecordCropWorkshopAudit extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 配套报工审核表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 双周计划明细关联主键
     */
    private String productBiweeklyPlanItemId;

    /**
     * 工作指令单顺序号主键
     */
    private String instructFormCropSortId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色(货号颜色)
     */
    private String colour;


    /**
     * 顺序号
     */
    private Integer serialNumber;


    /**
     * 尺码
     */
    private String measures;


    /**
     * 审核总件数
     */
    private Integer number;


    /**
     * 工段代码
     */
    private String workshopCode;


    /**
     * 工段名称
     */
    private String workshopName;


    /**
     * 审核状态(0-否  1-是)
     */
    private Boolean auditStatus;

    /**
     * 审核日期
     */
    private LocalDate auditDate;


    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


}
