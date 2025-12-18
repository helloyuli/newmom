package com.cnatii.mom.wms.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "更新成品仓调拨记录表VO")
public class FinishedTransferRecordPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "装箱区主键")
    private String packingAreaId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款号")
    private String modelCode;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "采购订单号")
    private String poNum;

    @Schema(description = "行号")
    private String rowNo;

    @Schema(description = "箱号")
    private Integer caseNo;

    @Schema(description = "原库区主键")
    private String originalAreaId;

    @Schema(description = "原库区名称")
    private String originalAreaName;

    @Schema(description = "调拨库区主键")
    private String transferAreaId;

    @Schema(description = "调拨库区名称")
    private String transferAreaName;

    @Schema(description = "调拨日期")
    private LocalDate transferDate;

    @Schema(description = "件数")
    private Integer quantity;

}
