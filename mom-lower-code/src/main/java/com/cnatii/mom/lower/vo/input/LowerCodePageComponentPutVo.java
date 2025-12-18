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
@Schema(description = "更新页面组件表VO")
public class LowerCodePageComponentPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页面组件表主键", required = true)
    @NotBlank(message = "页面组件表主键不能为空")
    private String id;

    @Schema(description = "页面组件名称")
    private String name;

    @Schema(description = "页面组件key值")
    private String componentKey;

    @Schema(description = "说明")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
