package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "新增裁剪检验关联表VO")
public class InspectRelationPostVo implements Serializable {

    private static final long serialVersionUID = 1L;


    @Schema(description = "crop_inspect表id")
    private String inspectId;

    @Schema(description = "crop_quality_test_project表id")
  //  @NotBlank(message = "crop_quality_test_project表id不能为空")
    private String qualityTestProjectId;

    @Schema(description = "项目代码")
  //  @NotBlank(message = "项目代码不能为空")
    private String qualityTestProjectCode;

    @Schema(description = "项目名称")
   // @NotBlank(message = "项目名称不能为空")
    private String qualityTestProjectName;

    @Schema(description = "数量")
  //  @NotNull(message = "数量不能为空")
    private Integer number;


}
