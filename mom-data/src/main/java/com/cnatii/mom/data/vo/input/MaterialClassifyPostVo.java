package com.cnatii.mom.data.vo.input;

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
 * 面辅料分类VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增面辅料分类VO")
@AllArgsConstructor
@NoArgsConstructor
public class MaterialClassifyPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号", required = true)
    private String tenantId;

    @Schema(description = "分类名称", required = true)
    @NotBlank(message = "分类名称不能为空")
    private String name;

    @Schema(description = "分类代码", required = true)
    @NotBlank(message = "分类代码不能为空")
    private String code;

    @Schema(description = "父级分类主键", required = true)
    private String parentId;

    @Schema(description = "层级主键", required = true)
    private String wholeCode;

    @Schema(description = "是否为最后一个层级", required = true)
    private Boolean lastNode;

    @Schema(description = "来源", required = true)
    private String source;

    @Schema(description = "面辅料类型(面料-ZF01、辅料-ZF02)")
    private String materialType;

    @Schema(description = "备注", required = true)
    private String memo;

    @Schema(description = "创建人", required = true)
    private String creator;

    @Schema(description = "修改人", required = true)
    private String updater;

}
