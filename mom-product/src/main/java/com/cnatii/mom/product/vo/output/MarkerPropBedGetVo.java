package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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
@Schema(description = "唛架床次表VO")
@AllArgsConstructor
@NoArgsConstructor
public class MarkerPropBedGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "唛架配比床次表主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String styleId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "唛架配比表主键")
    private String propId;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "部位代码")
    private String partCode;
}
