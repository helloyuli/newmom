package com.cnatii.mom.hanger.vo.input;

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
 * 款式工序流日志表VO
 * </p>
 *
 * @author sxm
 * @since 2024-01-06
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增款式工序流日志表VO")
public class RankProcessFlowLogPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "日志序号")
    @NotBlank(message = "日志序号不能为空")
    private String logNo;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "变更时间")
    @NotNull(message = "变更时间不能为空")
    private LocalDateTime chengeTime;

    @Schema(description = "修改人主键")
    @NotBlank(message = "修改人主键不能为空")
    private String chengePersonId;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String changePersonName;

    @Schema(description = "修改类型")
    @NotNull(message = "修改类型不能为空")
    private Byte changeType;

    @Schema(description = "变更字段")
    @NotBlank(message = "变更字段不能为空")
    private String changeField;

    @Schema(description = "变更前")
    @NotBlank(message = "变更前不能为空")
    private String changeBefore;

    @Schema(description = "变更后")
    @NotBlank(message = "变更后不能为空")
    private String changeAfter;

    @Schema(description = "人机排位主键")
    @NotBlank(message = "人机排位主键不能为空")
    private String rankId;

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
