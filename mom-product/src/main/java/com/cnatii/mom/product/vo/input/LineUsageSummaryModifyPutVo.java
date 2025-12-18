package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 线用量核算VO
 * </p>
 *
 * @author hucj
 * @since 2025-11-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新线用量核算VO")
public class LineUsageSummaryModifyPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Size(min = 1, message = "主键ID不能为空")
    @Schema(description = "主键ID")
    @NotNull(message = "主键ID不能为空")
    private List<String> idList;


    @NotNull(message = "增加量不能为空")
    @Schema(description = "增加量")
    private BigDecimal increasingAmount;

}
