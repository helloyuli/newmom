package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2024-11-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "VO")
public class YieldAutoCommitLogGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "顺序号(仅线外类型有当前字段)")
    private Integer printNextId;

    @Schema(description = "报工日期(年月日)")
    private LocalDate presentDate;

    @Schema(description = "产线ID")
    private String lineId;

    @Schema(description = "产线编号")
    private String lineCode;

    @Schema(description = "产线名称")
    private String lineName;

    @Schema(description = "状态(默认0:未处理|已处理:99)")
    private Integer approveStatus;

    /**
     * 状态(默认0:未处理|已处理:99)StatusEnum
     */
    private Integer logStatus;
    /**
     * 状态(默认0:未处理|已处理:99)StatusEnum
     */
    private String logStatusName;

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

    @Schema(description = "报工类型 1-线内报工  2-线外报工")
    private Integer reportType;

    @Schema(description = "备注")
    private String remark;


}
