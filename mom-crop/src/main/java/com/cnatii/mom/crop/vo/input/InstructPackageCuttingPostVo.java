package com.cnatii.mom.crop.vo.input;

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
 * 包次部位VO
 * </p>
 *
 * @author fyname
 * @since 2023-10-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增包次部位VO")
public class InstructPackageCuttingPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户id")
    @NotBlank(message = "租户id不能为空")
    private String tenantId;

    @Schema(description = "裁剪指令单包次打印记录主键")
    @NotBlank(message = "裁剪指令单包次打印记录主键不能为空")
    private String instructFormPrintId;

    @Schema(description = "款式部位主键")
    @NotBlank(message = "款式部位主键不能为空")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    @NotBlank(message = "款式部位编码不能为空")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    @NotBlank(message = "款式部位名称不能为空")
    private String modelPartName;

    @Schema(description = "非票打印图片地址")
    @NotBlank(message = "非票打印图片地址不能为空")
    private String printUrl;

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
