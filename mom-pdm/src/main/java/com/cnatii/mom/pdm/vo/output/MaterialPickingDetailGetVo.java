package com.cnatii.mom.pdm.vo.output;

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
 * 物料领料明细VO
 * </p>
 *
 * @author hcy
 * @since 2024-07-01
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "物料领料明细VO")
public class MaterialPickingDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "领料单详情明细主键")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "物料单明细主键")
    private String pdmMaterialId;

    @Schema(description = "物料编码")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "领料人")
    private String picker;

    @Schema(description = "领料人名称")
    private String pickerName;

    @Schema(description = "库存数量")
    private Integer inventoryNumber;

    @Schema(description = "出库数量")
    private Integer outboundNumber;

    @Schema(description = "剩余数量")
    private Integer surplusNumber;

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
