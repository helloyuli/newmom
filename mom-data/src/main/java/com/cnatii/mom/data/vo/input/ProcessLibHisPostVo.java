package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
 * 工序库历史表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工序库历史表VO")
public class ProcessLibHisPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "工序库主键")
    @NotBlank(message = "工序库主键不能为空")
    private String processId;

    @Schema(description = "工序版本")
    @NotNull(message = "工序版本不能为空")
    private Integer version;

    @Schema(description = "工序代码")
    @NotBlank(message = "工序代码不能为空")
    private String processCode;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processName;

    @Schema(description = "机种")
    @NotBlank(message = "机种不能为空")
    private String machineType;

    @Schema(description = "工段")
    @NotBlank(message = "工段不能为空")
    private String workshop;

    @Schema(description = "分析时间")
    @NotNull(message = "分析时间不能为空")
    private Integer analysisTime;

    @Schema(description = "宽放")
    @NotNull(message = "宽放不能为空")
    private BigDecimal widthSite;

    @Schema(description = "工序等级")
    @NotBlank(message = "工序等级不能为空")
    private String processLevel;

    @Schema(description = "难度系数")
    @NotNull(message = "难度系数不能为空")
    private BigDecimal difficultyLevel;

    @Schema(description = "标准时间")
    @NotNull(message = "标准时间不能为空")
    private Integer standTime;

    @Schema(description = "款式类型")
    private String styleType;

    @Schema(description = "部件")
    private String component;
    @Schema(description = "工价")
    @NotNull(message = "工价不能为空")
    private BigDecimal wages;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

    @Schema(description = "修改人名称")
    private String creator;

    @Schema(description = "修改人名称")
    private String createName;

    @Schema(description = "修改人名称")
    private LocalDateTime createTime;

}
