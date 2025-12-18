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
@Schema(description = "新增WMS仓储库区表VO")
public class WarehouseAreaPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "库区编号")
    private String areaCode;

    @Schema(description = "库区名称")
    @NotBlank(message = "库区名称不能为空")
    private String areaName;

    @Schema(description = "库区类型(1:拣货区 2:备料区）")
    @NotBlank(message = "库区类型(1:拣货区 2:备料区）不能为空")
    private String areaType;

    @Schema(description = "库区状态(1:启用 0:禁用)")
    @NotNull(message = "库区状态(1:启用 0:禁用)不能为空")
    private Boolean areaStatus;

    @Schema(description = "所属仓库id（来源:wms_warehouse）")
    @NotBlank(message = "所属仓库id（来源:wms_warehouse）不能为空")
    private String warehouseId;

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
