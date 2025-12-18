package com.cnatii.mom.hanger.vo.input;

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
 * VO
 * </p>
 *
 * @author zhuangwj
 * @since 2025-06-14
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增VO")
public class PatrolCheckBadPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "疵点ID")
    @NotBlank(message = "疵点ID不能为空")
    private String defectId;

    @Schema(description = "疵点")
    @NotBlank(message = "疵点不能为空")
    private String defectName;

    @Schema(description = "疵点")
    @NotBlank(message = "疵点不能为空")
    private String defectCode;

    @Schema(description = "部位编码")
    @NotBlank(message = "部位编码不能为空")
    private String partCode;

    @Schema(description = "部位")
    @NotBlank(message = "部位不能为空")
    private String partName;
}
