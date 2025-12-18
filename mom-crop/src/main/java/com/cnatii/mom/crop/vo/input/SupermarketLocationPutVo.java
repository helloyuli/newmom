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
 * 裁片超市库位VO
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
@Schema(description = "更新裁片超市库位VO")
public class SupermarketLocationPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "库位名称")
    @NotBlank(message = "库位区域不能为空")
    private String locationName;

    @Schema(description = "库位区域ID")
    @NotBlank(message = "库位区域不能为空")
    private String regId;

    @Schema(description = "禁用状态(0:禁用1:启用)")
    @NotNull(message = "禁用状态(0:禁用1:启用)不能为空")
    private Boolean locationStatus;
}
