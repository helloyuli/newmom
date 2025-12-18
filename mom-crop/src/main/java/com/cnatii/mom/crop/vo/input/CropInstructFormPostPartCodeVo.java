package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪指令单VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪指令单拉布VO")
public class CropInstructFormPostPartCodeVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪指令单主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "裁剪单号")
    private String cropCode;

    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "颜色")
    private String colourDetailName;

    @Schema(description = "裁次")
    private Integer cropTimes;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "布种规格")
    private String fabricSpecs;

    @Schema(description = "面料编码")
    private String materialCode;

    @Schema(description = "面料名称")
    private String materialName;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "部门编码")
    @NotBlank(message = "部门编码不能为空")
    private String workshopId;

    @Schema(description = "部门名称")
    @NotBlank(message = "部门名称不能为空")
    private String workshopName;

    @Schema(description = "拉布机编码")
    @NotBlank(message = "拉布机编码不能为空")
    private String spreaderId;

    @Schema(description = "拉布机名称")
    @NotBlank(message = "拉布机名称不能为空")
    private String spreaderName;

    @Schema(description = "拉布开始时间")
    @NotNull(message = "拉布开始时间不能为空")
    private LocalDateTime spreaderStartTime;

    @Schema(description = "拉布结束时间")
    @NotNull(message = "拉布结束时间不能为空")
    private LocalDateTime spreaderEndTime;

    @Schema(description = "裁剪开始时间")
    @NotNull(message = "裁剪开始时间不能为空")
    private LocalDateTime cropStartTime;

    @Schema(description = "裁剪结束时间")
    @NotNull(message = "裁剪结束时间不能为空")
    private LocalDateTime cropEndTime;

}
