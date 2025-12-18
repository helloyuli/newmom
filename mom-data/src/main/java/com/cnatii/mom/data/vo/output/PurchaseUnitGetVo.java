package com.cnatii.mom.data.vo.output;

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
 * 计量单位采购单位关联表VO
 * </p>
 *
 * @author zyj
 * @since 2025-08-02
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "计量单位采购单位关联表VO")
public class PurchaseUnitGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "计量单位采购单位关联表")
    private String id;

    @Schema(description = "租户ID")
    private String tenantId;

    @Schema(description = "计量单位主键")
    private String unitId;

    @Schema(description = "计量单位code")
    private String unitCode;

    @Schema(description = "计量单位name")
    private String unitName;

    @Schema(description = "采购单位")
    private String purchaseUnit;

    @Schema(description = "是否禁用(0-否,1-是)")
    private Boolean disableStatus;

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
