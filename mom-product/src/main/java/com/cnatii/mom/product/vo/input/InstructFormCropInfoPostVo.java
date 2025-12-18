package com.cnatii.mom.product.vo.input;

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
 * 工作指令单裁剪信息设置表VO
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工作指令单裁剪信息设置表VO")
public class InstructFormCropInfoPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    @NotBlank(message = "租户号不能为空")
    private String tenantId;

    @Schema(description = "工作指令单主键")
    @NotBlank(message = "工作指令单主键不能为空")
    private String instructFormId;

    @Schema(description = "工作指令单款式设置主键")
    @NotBlank(message = "工作指令单款式设置主键不能为空")
    private String instructSettingSortId;

    @Schema(description = "床次")
    @NotNull(message = "床次不能为空")
    private Integer bedCode;


    @Schema(description = "序号")
    @NotNull(message = "序号不能为空")
    private Integer sort;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String colour;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "本次计划数量")
    @NotNull(message = "本次计划数量不能为空")
    private Integer cropNum;

    @Schema(description = "马克配比数")
    @NotNull(message = "马克配比数不能为空")
    private Integer markerProp;

    @Schema(description = "唛架长度")
    @NotNull(message = "唛架长度不能为空")
    private Integer markerLength;

    @Schema(description = "裁剪层数")
    @NotNull(message = "裁剪层数不能为空")
    private Integer storey;

    @Schema(description = "最大件数")
    @NotNull(message = "最大件数不能为空")
    private Integer maxNum;

    @Schema(description = "最小件数")
    @NotNull(message = "最小件数不能为空")
    private Integer minNum;

    @Schema(description = "1-禁用,0-启用")
    @NotNull(message = "1-禁用,0-启用不能为空")
    private Boolean status;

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
