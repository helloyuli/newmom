package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁片车管理VO
 * </p>
 *
 * @author csy
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新裁片车管理VO")
public class SupermarketCarPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "裁片车编号")
    @NotBlank(message = "裁片车编号不能为空")
    private String carCode;

    @Schema(description = "裁片车类型")
    @NotBlank(message = "裁片车类型不能为空")
    private String carType;

    @Schema(description = "禁用状态(0:禁用1:启用)")
    @NotNull(message = "禁用状态(0:禁用1:启用)不能为空")
    private Boolean carStatus;

    @Schema(description = "当前库位ID")
    private String locationId;
}
