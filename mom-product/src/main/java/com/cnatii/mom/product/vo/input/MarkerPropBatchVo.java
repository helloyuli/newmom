package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 唛架配比批量处理表VO
 * </p>
 *
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "唛架配比批量处理表VO")
public class MarkerPropBatchVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;


    @Schema(description = "货号")
    private String articleNo;


    @Schema(description = "唛架批次主键")
    private String batchId;


}
