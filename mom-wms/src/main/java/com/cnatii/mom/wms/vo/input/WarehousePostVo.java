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
 * WMS仓库表VO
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
@Schema(description = "新增WMS仓库表VO")
public class WarehousePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "仓库编码")
    private String warehouseCode;

    @Schema(description = "仓库名称")
    @NotBlank(message = "仓库名称不能为空")
    private String warehouseName;

    @Schema(description = "仓库类型(1:成品仓2:面料仓3:辅料仓4:暂存仓)")
    @NotBlank(message = "仓库类型(1:成品仓2:面料仓3:辅料仓4:暂存仓)不能为空")
    private String warehouseType;

    @Schema(description = "仓库容量")
    private BigDecimal warehouseSum;

    @Schema(description = "可用容量")
    private BigDecimal warehouseUsesum;

    @Schema(description = "仓库地址")
    private String warehouseAddres;

    @Schema(description = "计量单位")
    private String warehouseUnit;

    @Schema(description = "仓库状态(1:启用 0:禁用)")
    @NotNull(message = "仓库状态(1:启用 0:禁用)不能为空")
    private Boolean warehouseStatus;

    @Schema(description = "联系人")
    private String contacter;

    @Schema(description = "联系人电话")
    private String contacterPhone;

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
