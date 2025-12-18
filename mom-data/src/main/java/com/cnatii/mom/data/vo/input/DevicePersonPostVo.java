package com.cnatii.mom.data.vo.input;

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
 * 设备操作员表VO
 * </p>
 *
 * @author hcy
 * @since 2025-05-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增设备操作员表VO")
public class DevicePersonPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户主键")
    @NotBlank(message = "租户主键不能为空")
    private String tenantId;

    @Schema(description = "设备id")
    private String deviceId;


    @Schema(description = "人员类型")
    @NotBlank(message = "人员类型不能为空")
    private String personType;

    @Schema(description = "操作人id")
    @NotBlank(message = "操作人id不能为空")
    private String userId;

    @Schema(description = "操作人name")
    @NotBlank(message = "操作人name不能为空")
    private String userName;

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
