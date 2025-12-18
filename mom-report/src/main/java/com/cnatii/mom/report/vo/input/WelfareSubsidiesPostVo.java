package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 固定薪及非福利性补贴VO
 * </p>
 *
 * @author lfh
 * @since 2025-04-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增固定薪及非福利性补贴VO")
public class WelfareSubsidiesPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户id")
    @NotBlank(message = "租户id不能为空")
    private String tenantId;

    @Schema(description = "月份")
    @NotBlank(message = "月份不能为空")
    private String month;

    @Schema(description = "项目")
    @NotBlank(message = "项目不能为空")
    private String project;

    @Schema(description = "金额")
    @NotNull(message = "金额不能为空")
    private BigDecimal amountOfMoney;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remark;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
