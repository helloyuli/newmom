package com.cnatii.mom.hanger.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * <p>
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-17
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增VO")
public class QualityCheckSizePostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "部位编码")
    @NotBlank(message = "部位编码不能为空")
    private String partCode;

    @Schema(description = "部位")
    @NotBlank(message = "部位不能为空")
    private String partName;

    @Schema(description = "数量")
    @NotNull(message = "数量不能为空")
    private Integer quantity;

    @Schema(description = "标准长度")
    @NotNull(message = "标准长度不能为空")
    private BigDecimal standardLength;

    @Schema(description = "实际长度")
    @NotNull(message = "实际长度不能为空")
    private BigDecimal actualLength;

    @Schema(description = "尺码")
    @NotNull(message = "尺码不能为空")
    private String sizeName;
    @Schema(description = "排序")
    @NotNull(message = "排序为空")
    private Integer sort;
}
