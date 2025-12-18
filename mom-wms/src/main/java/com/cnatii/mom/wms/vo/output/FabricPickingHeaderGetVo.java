package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 面料领料单主表VO
 * </p>
 *
 * @author lfh
 * @since 2024-08-09
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "面料领料单主表VO")
public class FabricPickingHeaderGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "面料领料单主表主键")
    private String id;

    @Schema(description = "面料领料单主表主键集合")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "物料编号")
    private String materialCode;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "套装标识")
    private String suit;

    @Schema(description = "状态 1正在发货，0未发货，2已发货")
    private Integer status;

    @Schema(description = "单位")
    private String inventoryUnit;

    @Schema(description = "应用码")
    private BigDecimal appNumber;

    @Schema(description = "领料日期")
    private LocalDate pickingTime;

    @Schema(description = "出库类型: 1面料领料单")
    private Boolean outType;

    @Schema(description = "领料车间")
    private String workshop;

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

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "裁剪任务号 1/2/3")
    private String cropTaskCode;

    @Schema(description = "布种 1/2/3")
    private String partCode;

    @Schema(description = "出库单号")
    private String outReceiptCode;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    private String fabricFinish;


}
