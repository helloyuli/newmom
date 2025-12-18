package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 针布类别VO
 * </p>
 *
 * @author fyname
 * @since 2023-12-01
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增针布类别VO")
public class ClothingTypePostVo implements Serializable {

    private static final long serialVersionUID = 1L;
    private String tenantId;

    @Schema(description = "针布代码")
    @NotBlank(message = "针布代码不能为空")
    private String code;

    @Schema(description = "针布名称")
    @NotBlank(message = "针布名称不能为空")
    private String name;

    @Schema(description = "备注")
    //@NotBlank(message = "备注不能为空")
    private String memo;

    @Schema(description = "创建人")
    //@NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    //@NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    //@NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    //@NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
