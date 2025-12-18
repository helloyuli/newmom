package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 报工记录表
 * </p>
 *
 * @author lfh
 * @since 2024-10-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class PrePlanReportRecord extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 产前计划主键
     */
    private String planId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 计划尺码主键
     */
    private String planSizeId;


    /**
     * 计划配置表主键
     */
    private String planConfId;


    /**
     * 流程编码
     */
    private String processCode;


    /**
     * 流程名称
     */
    private String processName;


    /**
     * 计划菲票表主键
     */
    private String planConfPrintId;


    /**
     * 报工时间
     */
    private LocalDateTime reportTime;


    /**
     * 报工用户主键
     */
    private String reportUserId;


    /**
     * 报工用户名称
     */
    private String reportUserName;


    /**
     * 报工数量
     */
    private Integer reorptCount;


    /**
     * 备注
     */
    private String memo;


    /**
     * 产前任务表主键
     * */
    private String jobId;
}
