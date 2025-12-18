package com.cnatii.mom.wms.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * WMS检验单计算损耗VO
 * </p>
 *
 * @author lfh
 * @since 2024-07-01
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "WMS检验单计算损耗VO")
public class QualityReceiptNumberVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "收货数量")
    private BigDecimal deliverySum;

    @Schema(description = "预估损耗比例%")
    private BigDecimal estimatedLossRatio;

    @Schema(description = "预估补损数量")
    private BigDecimal estimatedLossQuantity;

}
