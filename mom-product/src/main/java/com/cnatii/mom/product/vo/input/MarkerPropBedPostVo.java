package com.cnatii.mom.product.vo.input;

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
import java.math.BigDecimal;

/**
 * <p>
 * 唛架床次表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增唛架床次表VO")
public class MarkerPropBedPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String styleId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "唛架配比表主键")
    @NotBlank(message = "唛架配比表主键不能为空")
    private String propId;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "床次")
    @NotNull(message = "床次不能为空")
    private Integer bedCode;

    @Schema(description = "层数")
    @NotNull(message = "层数不能为空")
    private Integer storey;

    @Schema(description = "件份(马克配比)")
    @NotNull(message = "件份(马克配比)不能为空")
    private Integer marker;

    @Schema(description = "唛架长")
    @NotNull(message = "唛架长不能为空")
    private BigDecimal markerLength;

    @Schema(description = "用布量")
    @NotNull(message = "用布量不能为空")
    private BigDecimal clothUsage;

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
