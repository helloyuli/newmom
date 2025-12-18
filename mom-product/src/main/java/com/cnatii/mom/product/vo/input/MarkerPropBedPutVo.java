package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "更新唛架床次表VO")
public class MarkerPropBedPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "唛架配比床次表主键")
    private String id;

    @Schema(description = "唛架配比床次表主键")
    private String bedId;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "唛架配比表主键")
    private String propId;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "床次")
    private Integer bedCode;

    @Schema(description = "层数")
    private Integer storey;

    @Schema(description = "件份(马克配比)")
    private Integer marker;

    @Schema(description = "唛架长")
    private BigDecimal markerLength;

    @Schema(description = "用布量")
    private BigDecimal clothUsage;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
