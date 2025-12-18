package com.cnatii.mom.report.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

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
@Schema(description = "新增货号工价统计表VO")
public class ModelPriceStatisticsPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "月份")
    @NotBlank(message = "月份不能为空")
    private String month;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String colorDetail;

    @Schema(description = "订单总数量")
    @NotNull(message = "订单总数量不能为空")
    private Long sumOrderNum;

    @Schema(description = "入库数量")
    @NotNull(message = "入库数量不能为空")
    private Integer quantityReceived;

    @Schema(description = "裁床单价")
    @NotNull(message = "裁床单价不能为空")
    private BigDecimal cuttingBedUnitPrice;

    @Schema(description = "补片单价")
    @NotNull(message = "补片单价不能为空")
    private BigDecimal patchworkUnitPrice;

    @Schema(description = "验片单价")
    @NotNull(message = "验片单价不能为空")
    private BigDecimal unitPriceOfInspectedPieces;

    @Schema(description = "车缝单价")
    @NotNull(message = "车缝单价不能为空")
    private BigDecimal sewingUnitPrice;

    @Schema(description = "充绒单价")
    @NotNull(message = "充绒单价不能为空")
    private BigDecimal downFillingUnitPrice;

    @Schema(description = "模板机单价")
    @NotNull(message = "模板机单价不能为空")
    private BigDecimal templateMachineUnitPrice;

    @Schema(description = "配套线外组单价")
    @NotNull(message = "配套线外组单价不能为空")
    private BigDecimal accessoryLineExternalTeamUnitPrice;

    @Schema(description = "大烫单价")
    @NotNull(message = "大烫单价不能为空")
    private BigDecimal largeIroningUnitPrice;

    @Schema(description = "包装单价")
    @NotNull(message = "包装单价不能为空")
    private BigDecimal packagingUnitPrice;

    @Schema(description = "烫画单价")
    @NotNull(message = "烫画单价不能为空")
    private BigDecimal heatTransferUnitPrice;

    @Schema(description = "贴膜冲孔激光切工价")
    @NotNull(message = "贴膜冲孔激光切工价不能为空")
    private BigDecimal laminationLaborPrice;

    @Schema(description = "无缝/热压工价")
    @NotNull(message = "无缝/热压工价不能为空")
    private BigDecimal heatPressLaborPrice;

    @Schema(description = "车捆条单价")
    @NotNull(message = "车捆条单价不能为空")
    private BigDecimal seamingBindingUnitPrice;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
