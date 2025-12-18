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
 * WMS仓储库区表VO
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
@Schema(description = "WMS仓储库区表VO")
public class WarehouseAreaGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "库区id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "库区编号")
    private String areaCode;

    @Schema(description = "库区名称")
    private String areaName;

    @Schema(description = "库区类型1:拣货区 2:备料区")
    private String areaType;

    @Schema(description = "库区类型Name")
    private String areaTypeName;

    @Schema(description = "库区状态(1:启用 0:禁用)")
    private Boolean areaStatus;

    @Schema(description = "所属仓库id（来源:wms_warehouse）")
    private String warehouseId;

    @Schema(description = "所属仓库name（来源:wms_warehouse）")
    private String warehouseName;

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
