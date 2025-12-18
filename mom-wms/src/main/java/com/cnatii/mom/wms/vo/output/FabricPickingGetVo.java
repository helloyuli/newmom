package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 面料领料单VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-23
 */
@Data
@Accessors(chain = true)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "面料领料单VO")
public class FabricPickingGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "面料领料单主键")
    private String id;

    @Schema(description = "面料领料单主键集合")
    private List<String> idList;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    private String instructFormId;

    @Schema(description = "领料单号")
    private String pickingNumber;

    @Schema(description = "出库类型: 1面料领料单")
    private Integer outType;

    @Schema(description = "出库类型名称")
    private String outTypeName;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "1 自动，0 手动")
    private Integer orderFrom;

    @Schema(description = "订单来源")
    private String orderFromName;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "裁剪单号")
    private String cropCode;

        /**
     * 裁次  裁剪指令单过来的
     */
    @Schema(description = "裁次")
    private Integer cropTimes;


    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "裁剪流水id")
    private Integer flowingId;

    @Schema(description = "状态 1正在发货，0未发货，2已发货")
    private Integer status;

    @Schema(description = "状态名")
    private String statusName;

    @Schema(description = "应用码")
    private BigDecimal appNumber;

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

    /**
     * 尺码/顺序号(5xl:1-50)
     */
    @Schema(description = "尺码/顺序号(5xl:1-50)")
    private String sizeOrderNum;

    @Schema(description = "领料单汇总主表主键")
    private String fabricPickingHeaderId;

    @Schema(description = "套装标识")
    private String suit;

    @Schema(description = "面料编码")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "面料功能性")
    private String fabricFunctionality;

    @Schema(description = "面料后整理")
    private String fabricFinish;

    @Schema(description = "单位")
    private String inventoryUnit;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;
}
