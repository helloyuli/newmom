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
@Schema(description = "更新样衣打样管理VO")
public class PdmSampleMakingPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "打样ID")
    @NotBlank(message = "打样ID不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "样衣名称")
    private String sampleName;

    @Schema(description = "创建人ID")
    private String creator;

    @Schema(description = "创建人名")
    private String createName;

    @Schema(description = "修改人ID")
    private String updater;

    @Schema(description = "修改人名")
    private String updateName;

}
