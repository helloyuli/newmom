package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 裁片验片退供应商VO
 * </p>
 *
 * @author hcy
 * @since 2025-08-11
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新裁片验片退供应商VO")
public class DispatchReturnSupplierPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "菲票包码ID")
    private String instructFormPrintId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "颜色")
    private String color;

    @Schema(description = "布种")
    private String partCode;

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "款式部位主键")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    private String modelPartName;

    @Schema(description = "供应商ID")
    private String customerId;

    @Schema(description = "供应商名称")
    private String customerName;

    @Schema(description = "床次")
    private Integer bedNumber;

    @Schema(description = "件数")
    private Integer number;

    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "编码")
    private String code;

    @Schema(description = "退供发出状态(0-发出|1-回收)")
    private Boolean fallbackStatus;

}
