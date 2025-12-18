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
@Schema(description = "更新页面模块表VO")
public class LowerCodeModelPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "模块表主键", required = true)
    @NotBlank(message = "模块表主键不能为空")
    private String id;

    @Schema(description = "模块名称")
    private String name;

    @Schema(description = "模块归属")
    private String modelFrom;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

}
