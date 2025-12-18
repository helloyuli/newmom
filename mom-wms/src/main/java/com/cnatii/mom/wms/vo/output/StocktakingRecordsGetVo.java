package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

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
@Schema(description = "盘点记录VO")
public class StocktakingRecordsGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "盘点记录id")
    private String id;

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

    @Schema(description = "盘点类型(0:盘盈 1:盘亏)")
    private String stocktakingTypeName;

    @Schema(description = "盘点人")
    private String stocktakingName;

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


}
