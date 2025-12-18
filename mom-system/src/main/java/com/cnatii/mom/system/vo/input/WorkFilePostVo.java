package com.cnatii.mom.system.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;

/**
 * <p>
 * 公共文件库VO
 * </p>
 *
 * @author WangY
 * @since 2024-07-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增公共文件库VO")
public class WorkFilePostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "相关主键")
    @NotBlank(message = "相关主键不能为空")
    private String linkId;

    @Schema(description = "文件产生的相关节点")
    @NotBlank(message = "文件产生的相关节点不能为空")
    private String fileNode;

    @Schema(description = "文件类型")
    @NotBlank(message = "文件类型不能为空")
    private String fileType;

    @Schema(description = "链接")
    @NotBlank(message = "链接不能为空")
    private String url;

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
