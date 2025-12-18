package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * 填充信息VO
 * </p>
 *
 * @author claude
 * @since 2025-07-25
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "填充信息VO")
public class ModelStuffingInfoVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "使用部位")
    private String usePart;

    @Schema(description = "物料名称")
    private String materialName;

    @Schema(description = "填充量")
    private BigDecimal fillingAmount;

    @Schema(description = "填充类型: 0-羽绒、1-棉、2-其他 (参见 FillingType 枚举)")
    private Integer fillingType;
}