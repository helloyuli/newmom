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
 * WMS仓储库位表VO
 * </p>
 *
 * @author lfh
 * @since 2024-04-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增WMS仓储库位表VO")
public class WarehouseLocationPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "库位编号")
    private String locationCode;

    @Schema(description = "库位名称")
    @NotBlank(message = "库位名称不能为空")
    private String locationName;

    @Schema(description = "所属库区id")
    @NotBlank(message = "所属库区id不能为空")
    private String areaId;

    @Schema(description = "所属仓库id")
    @NotBlank(message = "所属仓库id不能为空")
    private String warehouseId;

    @Schema(description = "最低库存")
    private BigDecimal minStock;

    @Schema(description = "最高库存")
    private BigDecimal maxStock;

    @Schema(description = "计量单位")
    private String locationUnit;

    @Schema(description = "库位状态(1:启用 0:禁用)")
    @NotNull(message = "库位状态(1:启用 0:禁用)不能为空")
    private Boolean locationStatus;

    @Schema(description = "备注")
    private String remarks;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
