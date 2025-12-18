package com.cnatii.mom.product.vo.input;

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
 * 工作指令单表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工作指令单表VO")
public class InstructFormPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "启用禁用 1 启用, 0禁用")
    private Integer status;


    @Schema(description = "使用未使用用 1 被使用, 未使用")
    private Integer used;


    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String styleId;


    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String clothSeed;

    @Schema(description = "工作指令单号")
    @NotBlank(message = "工作指令单号不能为空")
    private String instructFormCode;

    @Schema(description = "创建人")
    @NotBlank(message = "创建人不能为空")
    private String creator;

    @Schema(description = "创建人名称")
    @NotBlank(message = "创建人名称不能为空")
    private String createName;

    @Schema(description = "修改人")
    @NotBlank(message = "修改人不能为空")
    private String updater;

    @Schema(description = "修改人名称")
    @NotBlank(message = "修改人名称不能为空")
    private String updateName;

}
