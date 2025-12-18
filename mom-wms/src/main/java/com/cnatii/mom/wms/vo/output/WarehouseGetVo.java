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
@Schema(description = "WMS仓库表VO")
public class WarehouseGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "仓库id")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "仓库编码")
    private String warehouseCode;

    @Schema(description = "仓库名称")
    private String warehouseName;

    @Schema(description = "仓库类型(1:成品仓2:面料仓3:辅料仓4:暂存仓)")
    private String warehouseType;

    @Schema(description = "仓库类型Name值")
    private String warehouseTypeName;

    @Schema(description = "仓库容量")
    private BigDecimal warehouseSum;

    @Schema(description = "可用容量")
    private BigDecimal warehouseUsesum;

    @Schema(description = "仓库地址")
    private String warehouseAddres;

    @Schema(description = "计量单位")
    private String warehouseUnit;

    @Schema(description = "仓库状态(1:启用 0:禁用)")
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
