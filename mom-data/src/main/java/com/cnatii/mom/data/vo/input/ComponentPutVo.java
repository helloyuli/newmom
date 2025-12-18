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
 * 部件VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "更新部件VO")
@NoArgsConstructor
@AllArgsConstructor
public class ComponentPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "部件主键", required = true)
    @NotBlank(message = "部件主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "部件代码")
    private String code;

    @Schema(description = "部件名称")
    private String name;
    @Schema(description = "部件类型")
    private String type;

    @Schema(description = "部件说明")
    private String explain;
    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "来源")
    private String source;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "创建人名称", required = true)
    private String createName;

    @Schema(description = "修改人名称", required = true)
    private String updateName;
}
