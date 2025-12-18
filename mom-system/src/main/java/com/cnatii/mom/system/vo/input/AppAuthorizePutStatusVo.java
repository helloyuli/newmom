package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 应用授权VO
 * </p>
 *
 * @author csy
 * @since 2023-09-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新应用状态VO")
public class AppAuthorizePutStatusVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "应用主键")
    @NotBlank(message = "应用主键不能为空")
    private String id;

    @Schema(description = "动作类型(1:授权动作|2:生成动作|3:禁用动作)")
    @NotBlank(message = "动作类型不能为空")
    private String actionType;

    @Schema(description = "操作状态(false|true)")
    private Boolean actionStatus;
}
