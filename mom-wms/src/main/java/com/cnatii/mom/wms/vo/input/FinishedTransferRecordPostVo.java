package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

/**
 * <p>
 * 成品仓调拨记录表VO
 * </p>
 *
 * @author zyj
 * @since 2025-09-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增成品仓调拨记录表VO")
public class FinishedTransferRecordPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "装箱区主键")
    @NotBlank(message = "装箱区主键不能为空")
    private String packingAreaId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "采购订单号")
    @NotBlank(message = "采购订单号不能为空")
    private String poNum;

    @Schema(description = "行号")
    @NotBlank(message = "行号不能为空")
    private String rowNo;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "箱号")
    @NotNull(message = "箱号不能为空")
    private Integer caseNo;

    @Schema(description = "原库区主键")
    @NotBlank(message = "原库区主键不能为空")
    private String originalAreaId;

    @Schema(description = "原库区名称")
    @NotBlank(message = "原库区名称不能为空")
    private String originalAreaName;

    @Schema(description = "调拨库区主键")
    @NotBlank(message = "调拨库区主键不能为空")
    private String transferAreaId;

    @Schema(description = "调拨库区名称")
    @NotBlank(message = "调拨库区名称不能为空")
    private String transferAreaName;

    @Schema(description = "调拨日期")
    @NotNull(message = "调拨日期不能为空")
    private LocalDate transferDate;

    @Schema(description = "件数")
    private Integer quantity;

}
