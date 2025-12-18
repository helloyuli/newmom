package com.cnatii.mom.hanger.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 产量站位平衡图VO
 * </p>
 *
 * @author csy
 * @since 2023-12-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "产量站位平衡图VO")
public class YieldStationBalanceQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "产线ID")
    @NotBlank(message = "产线ID不可为空")
    private String lineId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不可为空")
    private String articleNo;
}
