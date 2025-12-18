package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.util.List;

/**
 * <p>
 * 系列表VO
 * </p>
 *
 * @author WangY
 * @since 2023-09-07
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "更新系列表VO")
@AllArgsConstructor
@NoArgsConstructor
public class SeriesPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "系列表主键", required = true)
    @NotBlank(message = "系列表主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "系列代码")
    private String code;

    @Schema(description = "系列名称")
    private String name;

    @Schema(description = "所属板块主键列表")
    private List<String> businessPieceIdList;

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

}
