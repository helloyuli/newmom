package com.cnatii.mom.lower.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 页面模块表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增页面模块表VO")
public class LowerCodeModelPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "模块名称", required = true)
    @NotBlank(message = "模块名称不能为空")
    private String name;

    @Schema(description = "模块归属")
    private String modelFrom;

    @Schema(description = "创建人", required = true)
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "修改人", required = true)
    @NotBlank(message = "修改人不能为空")
    private String updater;

}
