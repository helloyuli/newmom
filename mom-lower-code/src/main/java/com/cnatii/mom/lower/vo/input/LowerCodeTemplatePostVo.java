package com.cnatii.mom.lower.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 导入模板表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-01
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增导入模板表VO")
public class LowerCodeTemplatePostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "模板名称", required = true)
    @NotBlank(message = "模板名称不能为空")
    private String name;

    @Schema(description = "模板下载地址", required = true)
    @NotBlank(message = "模板下载地址不能为空")
    private String templateUrl;

    @Schema(description = "下载文件名", required = true)
    @NotBlank(message = "下载文件名不能为空")
    private String fileName;

    @Schema(description = "下载文件类型", required = true)
    @NotBlank(message = "下载文件类型不能为空")
    private String fileType;

    @Schema(description = "模板备注", required = true)
    @NotBlank(message = "模板备注不能为空")
    private String memo;

    @Schema(description = "创建人主键", required = true)
    @NotNull(message = "创建人主键不能为空")
    private Long creator;

    @Schema(description = "修改人主键", required = true)
    @NotNull(message = "修改人主键不能为空")
    private Long updater;

}
