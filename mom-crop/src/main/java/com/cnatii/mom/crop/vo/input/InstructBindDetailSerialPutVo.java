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
@Schema(description = "更新裁剪拉布菲票B布种绑定,尺码对应顺序号VO")
public class InstructBindDetailSerialPutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "拉布记录主键")
    @NotBlank(message = "拉布记录主键不能为空")
    private String id;

    @Schema(description = "租户id")
    private String tenantId;

    @Schema(description = "裁剪任务单主键")
    private String instructFormId;

    @Schema(description = "绑定详情主键")
    private String instructBindDetailId;

    @Schema(description = "顺序号")
    private Integer serialNumber;

    @Schema(description = "计划件数")
    private Integer qualityPlan;

    @Schema(description = "可绑定件数")
    private Integer qualityWait;

    @Schema(description = "绑定件数")
    private Integer qualityBind;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

}
