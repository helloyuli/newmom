package com.cnatii.mom.crop.vo.input;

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
 * 配套齐套进度记录表VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增配套齐套进度记录表VO")
public class MatingKittingProgressPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "套装款号")
    private String suitModelCode;

    @Schema(description = "套装标识单个")
    private String suit;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "品名")
    @NotBlank(message = "品名不能为空")
    private String styleClassifyName;

    @Schema(description = "国家主键")
    @NotBlank(message = "国家主键不能为空")
    private String countryId;

    @Schema(description = "国家代码")
    @NotBlank(message = "国家代码不能为空")
    private String countryCode;

    @Schema(description = "国家名称")
    @NotBlank(message = "国家名称不能为空")
    private String countryName;

    @Schema(description = "裁剪指令单id")
    @NotBlank(message = "裁剪指令单id不能为空")
    private String productInstructCropId;

    @Schema(description = "裁剪指令单号")
    @NotBlank(message = "裁剪指令单号不能为空")
    private String productInstructCropCode;

    @Schema(description = "订单总数")
    @NotNull(message = "订单总数不能为空")
    private Integer orderNum;

    @Schema(description = "裁剪报工数")
    @NotNull(message = "裁剪报工数不能为空")
    private Integer cropReportNum;

    @Schema(description = "编号报工数")
    @NotNull(message = "编号报工数不能为空")
    private Integer bianhaoReportNum;

    @Schema(description = "裁片验片数")
    @NotNull(message = "裁片验片数不能为空")
    private Integer inspectNum;

    @Schema(description = "裁片外发数")
    @NotNull(message = "裁片外发数不能为空")
    private Integer dispatchOutNum;

    @Schema(description = "裁片回收数")
    @NotNull(message = "裁片回收数不能为空")
    private Integer dispatchInNum;

    @Schema(description = "回收验片数")
    @NotNull(message = "回收验片数不能为空")
    private Integer dispatchInspectNum;

    @Schema(description = "配套报工数")
    @NotNull(message = "配套报工数不能为空")
    private Integer cropReportRecordNum;

    @Schema(description = "配套数")
    @NotNull(message = "配套数不能为空")
    private Integer kittingNum;

    @Schema(description = "配套交接数")
    @NotNull(message = "配套交接数不能为空")
    private Integer kittingDeliverNum;

}
