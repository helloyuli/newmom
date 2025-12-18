package com.cnatii.mom.pdm.vo.output;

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
 * 研发机构月工资表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "研发机构月工资表VO")
public class AgencyMonthWagesGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "用户ID")
    private String userId;

    @Schema(description = "员工名称")
    private String userName;

    @Schema(description = "员工工号")
    private String workNo;

    @Schema(description = "班组主键")
    private String deptId;

    @Schema(description = "班组Code")
    private String deptCode;

    @Schema(description = "班组名称")
    private String deptName;

    @Schema(description = "机构编码(字典表)")
    private String agencyCode;

    @Schema(description = "机构名称(字典表)")
    private String agencyName;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "账单日期")
    private LocalDate billDate;

    @Schema(description = "评分")
    private BigDecimal rating;

    @Schema(description = "分值/元")
    private BigDecimal scorePerYuan;

    @Schema(description = "固定薪资")
    private BigDecimal fixedPay;

    @Schema(description = "计件薪资")
    private BigDecimal pieceRateSalary;

    @Schema(description = "加班时长")
    private BigDecimal overtimeHours;

    @Schema(description = "加班单价")
    private Integer overtimeUnitPrice;

    @Schema(description = "加班工资")
    private BigDecimal overtimePay;

    @Schema(description = "补贴")
    private BigDecimal subsidy;

    @Schema(description = "扣款")
    private BigDecimal deduction;

    @Schema(description = "最终工资")
    private BigDecimal finalSalary;

    @Schema(description = "备注")
    private String memo;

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

    @Schema(description = "同步状态(0:待审核|1:已审核|99:已同步)")
    private Integer syncStatus;

    @Schema(description = "同步状态(0:待审核|1:已审核|99:已同步)")
    private String syncStatusName;

    @Schema(description = "按钮状态(0:显示编辑 1:不显示按钮)")
    private Integer btnsStatus;


}
