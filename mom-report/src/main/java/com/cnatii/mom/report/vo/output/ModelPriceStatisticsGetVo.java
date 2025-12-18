package com.cnatii.mom.report.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 货号工价统计表VO
 * </p>
 *
 * @author WangY
 * @since 2024-10-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "货号工价统计表VO")
public class ModelPriceStatisticsGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "月份")
    private String month;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色")
    private String colorDetail;

    @Schema(description = "订单总数量")
    private Long sumOrderNum;

    @Schema(description = "入库数量")
    private Integer quantityReceived;

    @Schema(description = "裁床单价")
    private BigDecimal cuttingBedUnitPrice;

    @Schema(description = "补片单价")
    private BigDecimal patchworkUnitPrice;

    @Schema(description = "验片单价")
    private BigDecimal unitPriceOfInspectedPieces;

    @Schema(description = "车缝单价")
    private BigDecimal sewingUnitPrice;

    @Schema(description = "充绒单价")
    private BigDecimal downFillingUnitPrice;

    @Schema(description = "模板机单价")
    private BigDecimal templateMachineUnitPrice;

    @Schema(description = "配套线外组单价")
    private BigDecimal accessoryLineExternalTeamUnitPrice;

    @Schema(description = "大烫单价")
    private BigDecimal largeIroningUnitPrice;

    @Schema(description = "包装单价")
    private BigDecimal packagingUnitPrice;

    @Schema(description = "烫画单价")
    private BigDecimal heatTransferUnitPrice;

    @Schema(description = "贴膜冲孔激光切工价")
    private BigDecimal laminationLaborPrice;

    @Schema(description = "无缝/热压工价")
    private BigDecimal heatPressLaborPrice;

    @Schema(description = "车捆条单价")
    private BigDecimal seamingBindingUnitPrice;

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
