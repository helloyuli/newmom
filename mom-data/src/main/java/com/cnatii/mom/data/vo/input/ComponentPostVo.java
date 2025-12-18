package com.cnatii.mom.data.vo.input;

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
 * 部件VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "新增部件VO")
@NoArgsConstructor
@AllArgsConstructor
public class ComponentPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号", required = true)
    private String tenantId;

    @Schema(description = "部件代码", required = true)
    @NotBlank(message = "部件代码不能为空")
    private String code;

    @Schema(description = "部件名称", required = true)
    @NotBlank(message = "部件名称不能为空")
    private String name;
    @Schema(description = "部件类型", required = true)
//    @NotBlank(message = "部件类型不能为空")
    private String type;

    @Schema(description = "部件说明", required = true)
    private String explain;

    @Schema(description = "排序", required = true)
    private Integer sort;

    @Schema(description = "来源", required = true)
    private String source;

    @Schema(description = "备注", required = true)
    private String memo;

    @Schema(description = "创建人", required = true)
    private String creator;

    @Schema(description = "修改人", required = true)
    private String updater;

    @Schema(description = "创建人名称", required = true)
    private String createName;

    @Schema(description = "修改人名称", required = true)
    private String updateName;

}
