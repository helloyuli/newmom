package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * <p>
 * 裁剪拉布菲票B布种绑定,尺码对应顺序号VO
 * </p>
 *
 * @author fyname
 * @since 2023-12-12
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪拉布菲票B布种绑定,尺码对应顺序号VO")
public class InstructBindDetailSerialPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

//    @Schema(description = "租户id")
//    @NotBlank(message = "租户id不能为空")
//    private String tenantId;

    @Schema(description = "裁剪任务单主键")
    @NotBlank(message = "裁剪任务单主键不能为空")
    private String instructFormId;

    @Schema(description = "绑定详情主键")
//    @NotBlank(message = "绑定详情主键不能为空")
    private String instructBindDetailId;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer serialNumber;

    @Schema(description = "计划件数")
    @NotNull(message = "计划件数不能为空")
    private Integer qualityPlan;

    @Schema(description = "可绑定件数")
    @NotNull(message = "可绑定件数不能为空")
    private Integer qualityWait;

    @Schema(description = "绑定件数")
    @NotNull(message = "绑定件数不能为空")
    private Integer qualityBind;

//    @Schema(description = "创建人")
//    @NotBlank(message = "创建人不能为空")
//    private String creator;
//
//    @Schema(description = "创建人名称")
//    @NotBlank(message = "创建人名称不能为空")
//    private String createName;
//
//    @Schema(description = "修改人")
//    @NotBlank(message = "修改人不能为空")
//    private String updater;
//
//    @Schema(description = "修改人名称")
//    @NotBlank(message = "修改人名称不能为空")
//    private String updateName;

}
