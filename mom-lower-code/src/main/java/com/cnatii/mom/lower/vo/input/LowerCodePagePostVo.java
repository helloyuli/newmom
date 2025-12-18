package com.cnatii.mom.lower.vo.input;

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
 * 页面表VO
 * </p>
 *
 * @author WangY
 * @since 2023-08-30
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增页面表VO")
@AllArgsConstructor
@NoArgsConstructor
public class LowerCodePagePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主页面主键")
    private String parentId;

    @Schema(description = "页面名称", required = true)
    @NotBlank(message = "页面名称不能为空")
    private String name;

    @Schema(description = "模块主键", required = true)
    @NotBlank(message = "模块主键不能为空")
    private String modelId;

    @Schema(description = "仅展示数据", required = true)
    @NotBlank(message = "仅展示数据不能为空")
    private Byte onlyData;

    @Schema(description = "缩写名称", required = true)
    @NotBlank(message = "缩写名称不能为空")
    private String shortName;

    @Schema(description = "页面类型", required = true)
    @NotBlank(message = "页面类型不能为空")
    private String pageType;

    @Schema(description = "页面配置", required = true)
    @NotBlank(message = "页面配置不能为空")
    private String tableConfig;

    @Schema(description = "接口主键", required = true)
    @NotBlank(message = "接口主键不能为空")
    private String interfaceId;

    @Schema(description = "通用接口接口类型", required = true)
    @NotBlank(message = "通用接口接口类型不能为空")
    private String commonInterfaceType;

    @Schema(description = "组件主键", required = true)
    @NotBlank(message = "组件主键不能为空")
    private String componentId;

    @Schema(description = "创建人", required = true)
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "修改人", required = true)
    @NotBlank(message = "修改人不能为空")
    private String updater;

}
