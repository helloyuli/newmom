package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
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
@Schema(description = "更新固定薪及非福利性补贴VO")
public class WelfareSubsidiesPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "固定薪及非福利性补贴")
    @NotBlank(message = "固定薪及非福利性补贴不能为空")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "项目")
    private String project;

    @Schema(description = "金额")
    private BigDecimal amountOfMoney;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
