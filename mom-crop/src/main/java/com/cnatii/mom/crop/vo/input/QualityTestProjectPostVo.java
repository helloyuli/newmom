package com.cnatii.mom.crop.vo.input;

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
 * 检验项目VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-13
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增检验项目VO")
public class QualityTestProjectPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "项目代码")
    @NotBlank(message = "项目代码不能为空")
    private String code;

    @Schema(description = "项目名称")
    @NotBlank(message = "项目名称不能为空")
    private String name;

    @Schema(description = "标签代码")
    private String labelCode;

    @Schema(description = "标签名称")
    private String labelName;

    @Schema(description = "质检分类主键")
    private String typeId;
    @Schema(description = "质检分类类型")
    private String typeCode;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "是否对外状态(1-是,0-否)")
    private Boolean foreignFlag;

    @Schema(description = "状态")
    private Boolean status;

    @Schema(description = "备注")
    private String memo;


}
