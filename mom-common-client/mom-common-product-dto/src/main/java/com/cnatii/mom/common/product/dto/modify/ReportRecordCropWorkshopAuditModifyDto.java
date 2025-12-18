package com.cnatii.mom.common.product.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 配套报工审核表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-05-27
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ReportRecordCropWorkshopAuditModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 配套报工审核表主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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
     * 审核数量
     */
    private Integer auditNumber;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

}
