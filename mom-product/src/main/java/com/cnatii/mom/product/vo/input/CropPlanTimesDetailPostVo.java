package com.cnatii.mom.product.vo.input;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


/**
 * <p>
 * 裁剪计划裁次详情表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪计划裁次详情表VO")
public class CropPlanTimesDetailPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划主键")
    @NotBlank(message = "裁剪计划主键不能为空")
    private String cropPlanId;

    @Schema(description = "裁剪计划裁次表主键")
    @NotBlank(message = "裁剪计划裁次表主键不能为空")
    private String cropPlanTimesId;

    @Schema(description = "指令单序号")
    @NotNull(message = "指令单序号不能为空")
    private Integer instructFormDetailId;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "部位代码")
    @NotBlank(message = "部位代码不能为空")
    private String partCode;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "接图张数")
    @NotNull(message = "接图张数不能为空")
    private Integer imageNum;

    @Schema(description = "唛架配比")
    @NotNull(message = "唛架配比不能为空")
    private Integer sizeMarker;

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

    @Schema(description = "工作指令单裁剪信息设置表主键")
    private String instructFormCropInfoId;

    @Schema(description = "工作指令单关联的顺序号")
    private String sortNumber;

    @Schema(description = "A布顺序号以及对应件数")
    private String sortQuality;

    @Schema(description = "yd码")
    private BigDecimal ydYard;

    @Schema(description = "编号")
    private String code;
}
