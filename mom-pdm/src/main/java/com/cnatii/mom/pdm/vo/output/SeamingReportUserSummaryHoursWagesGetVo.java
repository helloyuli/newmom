package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 缝制报工用户特殊工时表VO
 * </p>
 *
 * @author hcy
 * @since 2025-07-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "缝制报工用户特殊工时表VO")
public class SeamingReportUserSummaryHoursWagesGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式id")
    private String modelId;

    @Schema(description = "款式编码")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "缝制报工用户汇总主键")
    private String seamingReportUserSummaryId;

    @Schema(description = "工时类型(1:协助|2-异常)")
    private Integer wagesType;

    @Schema(description = "协助人")
    private String assistUserId;

    @Schema(description = "协助人name")
    private String assistUserName;

    @Schema(description = "异常类型问题code")
    private String problemTypeCode;

    @Schema(description = "异常类型问题name")
    private String problemTypeName;

    @Schema(description = "工时")
    private BigDecimal hours;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "目标用户ID")
    private String targetUserId;

    @Schema(description = "目标用户名称")
    private String targetUserName;

    
    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


}
