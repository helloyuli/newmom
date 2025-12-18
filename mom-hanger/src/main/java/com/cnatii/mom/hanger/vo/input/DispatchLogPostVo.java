package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 派工日志表VO
 * </p>
 *
 * @author WangY
 * @since 2025-03-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增派工日志表VO")
public class DispatchLogPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "派工主键")
    @NotBlank(message = "派工主键不能为空")
    private String dispatchId;

    @Schema(description = "操作人")
    @NotBlank(message = "操作人不能为空")
    private String operator;

    @Schema(description = "操作人名称")
    @NotBlank(message = "操作人名称不能为空")
    private String operatorName;

    @Schema(description = "操作时间")
    @NotNull(message = "操作时间不能为空")
    private LocalDateTime operateTime;

    @Schema(description = "操作信息")
    @NotBlank(message = "操作信息不能为空")
    private String operateInfo;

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
