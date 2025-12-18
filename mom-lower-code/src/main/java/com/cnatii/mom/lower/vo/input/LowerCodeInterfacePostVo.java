package com.cnatii.mom.lower.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 页面接口表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增页面接口表VO")
public class LowerCodeInterfacePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "模块表主键", required = true)
    @NotBlank(message = "模块表主键不能为空")
    private String modelId;

    @Schema(description = "名称", required = true)
    @NotBlank(message = "名称不能为空")
    private String name;

    @Schema(description = "地址", required = true)
    @NotBlank(message = "地址不能为空")
    private String url;

    @Schema(description = "备注", required = true)
    @NotBlank(message = "备注不能为空")
    private String memo;

    @Schema(description = "创建人", required = true)
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "修改人", required = true)
    @NotBlank(message = "修改人不能为空")
    private String updater;

}
