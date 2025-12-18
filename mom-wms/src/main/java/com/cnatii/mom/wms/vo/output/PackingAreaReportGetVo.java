package com.cnatii.mom.wms.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 成品仓装箱区表VO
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
@Schema(description = "成品仓装箱区表VO")
public class PackingAreaReportGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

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

    @Schema(description = "箱数")
    private Integer caseNo;

    @Schema(description = "件数")
    private Integer packingQuantity;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "出货日期")
    private LocalDate shippingDate;

    @Schema(description = "入库日期")
    private LocalDate receiptDate;

    @Schema(description = "调拨日期")
    private LocalDate transferDate;
}
