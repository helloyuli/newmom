package com.cnatii.mom.product.vo.input;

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
 * 裁剪指令单主表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-21
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪指令单主表VO")
public class InstructCropPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款式code")
    @NotBlank(message = "款式code不能为空")
    private String modelCode;

    @Schema(description = "裁剪指令单号")
    @NotBlank(message = "裁剪指令单号不能为空")
    private String instructCropCode;

    @Schema(description = "品牌主键")
    @NotBlank(message = "品牌主键不能为空")
    private String brandId;

    @Schema(description = "品牌名称")
    @NotBlank(message = "品牌名称不能为空")
    private String brandName;

    @Schema(description = "季度code")
    @NotBlank(message = "季度code不能为空")
    private String quarterDictionaryDetailCode;

    @Schema(description = "季度name")
    @NotBlank(message = "季度name不能为空")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段code")
    @NotBlank(message = "阶段code不能为空")
    private String stageDictionaryDetailCode;

    @Schema(description = "阶段name")
    @NotBlank(message = "阶段name不能为空")
    private String stageDictionaryDetailName;

    @Schema(description = "品类主键")
    @NotBlank(message = "品类主键不能为空")
    private String styleClassifyId;

    @Schema(description = "品类-name")
    @NotBlank(message = "品类-name不能为空")
    private String styleClassifyName;

    @Schema(description = "裁剪指令单类型(1-销售订单 2-补裁 3-培训样)")
    private Integer instructCropType;


    @Schema(description = "国家主键")
    private String countryId;

    @Schema(description = "国家代码")
    private String countryCode;


    @Schema(description = "国家名称")
    private String countryName;


    @Schema(description = "订单批次")
    @NotBlank(message = "订单批次不能为空")
    private String orderBatch;

    @Schema(description = "订单批次中文")
    @NotBlank(message = "订单批次中文不能为空")
    private String orderBatchName;

    @Schema(description = "指令单状态(1-待唛架 2-待下发 3-部分下发 4-已下发)")
    @NotNull(message = "指令单状态(1-待唛架 2-待下发 3-部分下发 4-已下发)不能为空")
    private Integer cropStatus;

    @Schema(description = "生产单主键")
    @NotBlank(message = "生产单主键不能为空")
    private String productionOrderId;


    @Schema(description = "生产单编码")
    private String productionNumber;


}
