package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 计时工资表VO
 * </p>
 *
 * @author WangY
 * @since 2024-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "计时工资表VO")
public class HourlySalaryGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "排序号")
    private Integer sortNumber;

    @Schema(description = "工号")
    private String workNo;

    @Schema(description = "姓名")
    private String name;

    @Schema(description = "部门全称")
    private String departmentFullName;

    @Schema(description = "职称")
    private String title;

    @Schema(description = "基本工资")
    private BigDecimal baseSalary;

    @Schema(description = "带薪假汇总工资")
    private BigDecimal paidLeaveTotalSalary;

    @Schema(description = "法定休班工资")
    private BigDecimal statutoryHolidaySalary;

    @Schema(description = "工作日加班工资")
    private BigDecimal weekdayOvertimeSalary;

    @Schema(description = "周末加班工资")
    private BigDecimal weekendOvertimeSalary;

    @Schema(description = "法定加班工资")
    private BigDecimal statutoryOvertimeSalary;

    @Schema(description = "合计")
    private BigDecimal totalSalary;

    @Schema(description = "病假")
    private BigDecimal sickLeave;

    @Schema(description = "工伤假")
    private BigDecimal workInjuryLeave;

    @Schema(description = "陪产假")
    private BigDecimal maternityLeave;

    @Schema(description = "丧假")
    private BigDecimal bereavementLeave;

    @Schema(description = "导入日期")
    private String importDate;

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
