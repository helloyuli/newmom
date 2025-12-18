package com.cnatii.mom.hanger.vo.input;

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
 * 鸟勾存储站位库存明细(衣架级别)VO
 * </p>
 *
 * @author lfh
 * @since 2024-03-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增鸟勾存储站位库存明细(衣架级别)VO")
public class BirdStorageDetailsPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户ID")
    @NotBlank(message = "租户ID不能为空")
    private String tenantId;

    @Schema(description = "关联鸟勾存储站位库存id")
    @NotBlank(message = "关联鸟勾存储站位库存id不能为空")
    private String birdStorageId;

    @Schema(description = "衣架id")
    @NotBlank(message = "衣架id不能为空")
    private String carrierId;

    @Schema(description = "衣架编号")
    @NotBlank(message = "衣架编号不能为空")
    private String carrierCode;

    @Schema(description = "站位id")
    @NotBlank(message = "站位id不能为空")
    private String stationId;

    @Schema(description = "站位编号")
    @NotBlank(message = "站位编号不能为空")
    private String stationCode;

    @Schema(description = "站位名称")
    @NotBlank(message = "站位名称不能为空")
    private String stationName;

    @Schema(description = "产线id")
    @NotBlank(message = "产线id不能为空")
    private String lineId;

    @Schema(description = "产线名称")
    @NotBlank(message = "产线名称不能为空")
    private String lineName;

    @Schema(description = "产线编号")
    @NotBlank(message = "产线编号不能为空")
    private String lineCode;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String style;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Schema(description = "国家名称")
    @NotBlank(message = "国家名称不能为空")
    private String countryName;

    @Schema(description = "国家编号")
    @NotBlank(message = "国家编号不能为空")
    private String countryCode;

    @Schema(description = "排序队列值")
    @NotNull(message = "排序队列值不能为空")
    private Long trainSort;

    @Schema(description = "鸟勾衣架在库状态(0:未出库1:已出库)")
    @NotNull(message = "鸟勾衣架在库状态(0:未出库1:已出库)不能为空")
    private Long bridStorageDetailsStatus;

    @Schema(description = "单件流id")
    @NotBlank(message = "单件流id不能为空")
    private String singleFlowId;

    @Schema(description = "单件流编号")
    @NotBlank(message = "单件流编号不能为空")
    private String singleFlowCode;

    @Schema(description = "备注")
    @NotBlank(message = "备注不能为空")
    private String remarks;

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
