package com.cnatii.mom.hanger.vo.input;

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
 * 吊挂检验项目VO
 * </p>
 *
 * @author liyang
 * @since 2024-04-28
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新吊挂检验项目VO")
public class QualityProjectPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "检验项目主键")
    @NotBlank(message = "检验项目主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "项目代码")
    private String code;

    @Schema(description = "项目名称")
    private String name;

    @Schema(description = "排序")
    private Integer sort;

    @Schema(description = "是否对外状态(1-是,0-否)")
    private Boolean foreignFlag;

    @Schema(description = "状态")
    private Boolean status;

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
