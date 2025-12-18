package com.cnatii.mom.crop.vo.input;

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
 * 裁剪检验关联表VO
 * </p>
 *
 * @author liyang
 * @since 2023-10-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新裁剪检验关联表VO")
public class InspectRelationPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "crop_inspect表id")
    private String inspectId;

    @Schema(description = "crop_quality_test_project表id")
    private String qualityTestProjectId;

    @Schema(description = "项目代码")
    private String qualityTestProjectCode;

    @Schema(description = "项目名称")
    private String qualityTestProjectName;

    @Schema(description = "数量")
    private Integer number;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
