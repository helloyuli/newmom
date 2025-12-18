package com.cnatii.mom.wms.vo.input;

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
 * 盘点记录VO
 * </p>
 *
 * @author lfh
 * @since 2024-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增盘点记录VO")
public class StocktakingRecordsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "关联库存id")
    private String stockReceiptId;

    @Schema(description = "库存数量")
    private BigDecimal stockQuantity;

    @Schema(description = "盘点数量")
    private BigDecimal stocktakingQuantity;

    @Schema(description = "盘点类型(0:盘盈 1:盘亏)")
    private Integer stocktakingType;

    @Schema(description = "盘点人")
    private String stocktakingName;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
