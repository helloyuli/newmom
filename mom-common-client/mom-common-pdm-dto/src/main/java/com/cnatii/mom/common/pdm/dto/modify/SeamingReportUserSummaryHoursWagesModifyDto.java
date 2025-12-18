package com.cnatii.mom.common.pdm.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 缝制报工用户特殊工时表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class SeamingReportUserSummaryHoursWagesModifyDto implements Serializable {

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
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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

    /**
     * 套装标识单个
     */
    private String suit;
}
