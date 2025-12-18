package com.cnatii.mom.data.vo.input;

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
@Schema(description = "更新设备操作员表VO")
public class DevicePersonPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "设备操作员主键")
    @NotBlank(message = "设备操作员主键不能为空")
    private String id;

    @Schema(description = "租户主键")
    private String tenantId;

    @Schema(description = "设备id")
    private String deviceId;


    @Schema(description = "人员类型")
    private String personType;

    @Schema(description = "操作人id")
    private String userId;

    @Schema(description = "操作人name")
    private String userName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
