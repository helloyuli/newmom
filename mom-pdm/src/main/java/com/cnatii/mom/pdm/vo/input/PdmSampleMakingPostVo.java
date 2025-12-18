package com.cnatii.mom.pdm.vo.input;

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
 * 样衣打样管理VO
 * </p>
 *
 * @author csy
 * @since 2024-06-07
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增样衣打样管理VO")
public class PdmSampleMakingPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "样衣名称")
    @NotBlank(message = "样衣名称不能为空")
    private String sampleName;

    @Schema(description = "创建人ID")
    @NotBlank(message = "创建人ID不能为空")
    private String creator;

    @Schema(description = "创建人名")
    @NotBlank(message = "创建人名不能为空")
    private String createName;

    @Schema(description = "修改人ID")
    @NotBlank(message = "修改人ID不能为空")
    private String updater;

    @Schema(description = "修改人名")
    @NotBlank(message = "修改人名不能为空")
    private String updateName;

}
