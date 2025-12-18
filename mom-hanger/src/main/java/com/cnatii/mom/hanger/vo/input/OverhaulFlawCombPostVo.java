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
 * 检修疵点记录表VO
 * </p>
 *
 * @author csy
 * @since 2023-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增检修疵点记录表VO")
public class OverhaulFlawCombPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "检修工序ID")
    @NotBlank(message = "检修工序ID不能为空")
    private String processLibId;

    @Schema(description = "检修疵点ID")
    @NotBlank(message = "检修疵点ID不能为空")
    private String flawId;

    @Schema(description = "产线类型: 1线内, 2线外")
    private Integer lineType;

}
