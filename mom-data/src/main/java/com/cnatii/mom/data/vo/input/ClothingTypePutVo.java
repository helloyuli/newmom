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
@Schema(description = "更新针布类别VO")
public class ClothingTypePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "计量单位主键")
    @NotBlank(message = "计量单位主键不能为空")
    private String id;
    private String tenantId;

    @Schema(description = "针布代码")
    @NotBlank(message = "针布代码不能为空")
    private String code;

    @Schema(description = "针布名称")
    @NotBlank(message = "针布名称不能为空")
    private String name;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
