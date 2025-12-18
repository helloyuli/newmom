package com.cnatii.mom.lower.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 页面组件表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增页面组件表VO")
public class LowerCodePageComponentPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页面组件名称", required = true)
    @NotBlank(message = "页面组件名称不能为空")
    private String name;

    @Schema(description = "页面组件key值", required = true)
    @NotBlank(message = "页面组件key值不能为空")
    private String componentKey;

    @Schema(description = "说明", required = true)
    @NotBlank(message = "说明不能为空")
    private String memo;

    @Schema(description = "创建人", required = true)
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "修改人", required = true)
    @NotBlank(message = "修改人不能为空")
    private String updater;

}
