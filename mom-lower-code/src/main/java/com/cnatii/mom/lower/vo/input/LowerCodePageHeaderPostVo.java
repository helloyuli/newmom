package com.cnatii.mom.lower.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 页面列表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增页面列表VO")
public class LowerCodePageHeaderPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页面主键", required = true)
    @NotBlank(message = "页面主键不能为空")
    private String pageId;

    @Schema(description = "父表头主键", required = true)
    @NotBlank(message = "父表头主键不能为空")
    private String parentId;

    @Schema(description = "类型", required = true)
    @NotBlank(message = "类型不能为空")
    private String valueType;

    @Schema(description = "表头名称", required = true)
    @NotBlank(message = "表头名称不能为空")
    private String title;

    @Schema(description = "表头代码", required = true)
    @NotBlank(message = "表头代码不能为空")
    private String dataIndex;

    @Schema(description = "创建人", required = true)
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "修改人", required = true)
    @NotBlank(message = "修改人不能为空")
    private String updater;

}
