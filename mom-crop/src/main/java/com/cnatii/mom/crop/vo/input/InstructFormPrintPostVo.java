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
 * 裁剪指令单包次打印记录VO
 * </p>
 *
 * @author fyname
 * @since 2023-11-15
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增裁剪指令单包次打印记录VO")
public class InstructFormPrintPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "租户id")
    @NotBlank(message = "租户id不能为空")
    private String tenantId;

    @Schema(description = "裁剪指令单主键")
    @NotBlank(message = "裁剪指令单主键不能为空")
    private String instructFormId;

    @Schema(description = "裁剪单号")
    @NotBlank(message = "裁剪单号不能为空")
    private String cropCode;

    @Schema(description = "裁剪裁次主键")
    @NotBlank(message = "裁剪裁次主键不能为空")
    private String cropPlanTimesId;

    @Schema(description = "床次")
    @NotNull(message = "床次不能为空")
    private Integer bedNumber;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "颜色")
    @NotBlank(message = "颜色不能为空")
    private String color;

    @Schema(description = "款式部位主键")
    @NotBlank(message = "款式部位主键不能为空")
    private String modelPartId;

    @Schema(description = "款式部位编码")
    @NotBlank(message = "款式部位编码不能为空")
    private String modelPartCode;

    @Schema(description = "款式部位名称")
    @NotBlank(message = "款式部位名称不能为空")
    private String modelPartName;

    @Schema(description = "款式主键")
    @NotBlank(message = "款式主键不能为空")
    private String modelId;

    @Schema(description = "款号")
    @NotBlank(message = "款号不能为空")
    private String modelCode;

    @Schema(description = "裁次")
    @NotNull(message = "裁次不能为空")
    private Integer cropTimes;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "顺序号")
    @NotNull(message = "顺序号不能为空")
    private Integer nextId;

    @Schema(description = "包次")
    @NotNull(message = "包次不能为空")
    private String packageNumber;

    @Schema(description = "件数")
    @NotNull(message = "件数不能为空")
    private Integer number;

    @Schema(description = "打印次数")
    @NotNull(message = "打印次数不能为空")
    private Integer printNumber;

    @Schema(description = "件/份")
    @NotBlank(message = "件/份不能为空")
    private String piecesCopy;

    @Schema(description = "包每次")
    @NotBlank(message = "包每次不能为空")
    private String pgNumber;

    @Schema(description = "流转方向")
    @NotBlank(message = "流转方向不能为空")
    private String flowDirection;

    @Schema(description = "床次顺序号")
    @NotNull(message = "床次顺序号不能为空")
    private Integer sort;

    @Schema(description = "编码")
    @NotBlank(message = "编码不能为空")
    private String code;

    @Schema(description = "分包报工状态:0未报工,1已报工")
    @NotNull(message = "分包报工状态:0未报工,1已报工不能为空")
    private Byte status;


    @Schema(description = "0小包,1大包")
    @NotNull(message = "0小包,1大包不能为空")
    private Integer printType;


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


    /**
     * 菲票父id 默认0
     */
    @Schema(description = "菲票父id 默认0")
    private String parentId;
    /**
     * 菲票国家code拼接
     */
    private String countryCodeJoint;

    /**
     * 国家id拼接
     */
    private String countryIdJoint;
}
