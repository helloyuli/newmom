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
@Schema(description = "WMS仓储库位表VO")
public class WarehouseLocationGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "库位id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "库位编号")
    private String locationCode;

    @Schema(description = "库位名称")
    private String locationName;

    @Schema(description = "所属库区id")
    private String areaId;

    @Schema(description = "所属库区Name")
    private String areaName;

    @Schema(description = "所属仓库id")
    private String warehouseId;

    @Schema(description = "所属仓库Name")
    private String warehouseName;

    @Schema(description = "最低库存")
    private BigDecimal minStock;

    @Schema(description = "最高库存")
    private BigDecimal maxStock;

    @Schema(description = "计量单位")
    private String locationUnit;

    @Schema(description = "库位状态(1:启用 0:禁用)")
    private Boolean locationStatus;

    @Schema(description = "备注")
    private String remarks;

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

    @Schema(description = "二维码code")
    private String qrCode;


}
