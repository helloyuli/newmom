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
import java.math.BigDecimal;

/**
 * <p>
 * 唛架床次明细保存套装身布种
 * </p>

 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "唛架床次明细保存套装身布种")
public class MarkerPropBedBunSaveSuitVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "批次主键")
    private String batchId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "部位")
    private String partCode;

    @Schema(description = "主身部位")
    private String indexPartCode;

    @Schema(description = "套装t1")
    private String partCodeT1;
    @Schema(description = "套装t2")
    private String partCodeT2;

    @Schema(description = "裁剪指令单主表id")
    private String productInstructCropId;
}
