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
import java.util.List;

/**
 * <p>
 * 顺序号以及对应的件数	VO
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
@Schema(description = "新增顺序号以及对应的件数VO")
public class InstructBindDetailPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

//    @Schema(description = "租户id")
//    @NotBlank(message = "租户id不能为空")
//    private String tenantId;

    @Schema(description = "裁剪任务单主键")
    @NotBlank(message = "裁剪任务单主键不能为空")
    private String instructFormId;

    @Schema(description = "拉布绑定主键")
//    @NotBlank(message = "拉布绑定主键不能为空")
    private String instructBindId;

    @Schema(description = "货号")
    @NotBlank(message = "货号不能为空")
    private String articleNo;

    @Schema(description = "尺码")
    @NotBlank(message = "尺码不能为空")
    private String measures;

    @Schema(description = "裁次详情主键")
    @NotBlank(message = "裁次详情主键不能为空")
    private String cropPlanTimesId;


    /**
     * 裁剪任务单分配id(多个任务同时打印，数据值从这里面选)
     */
    @Schema(description = "裁剪任务单分配id")
    @NotBlank(message = "裁剪任务单分配id不能为空")
    private String cropInstructFormAllocationId;

    @Schema(description = "计划层数")
    @NotNull(message = "计划层数不能为空")
    private Integer currentStorey;

    @Schema(description = "布种")
    @NotBlank(message = "布种不能为空")
    private String partCode;

    @Schema(description = "唛架配比")
    @NotNull(message = "唛架配比不能为空")
    private Integer sizeMarker;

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

    /**
     * 尺码绑定的顺序号详情
     */
    @Schema(description = "尺码绑定的顺序号详情")
    private List<InstructBindDetailSerialPostVo> instructBindDetailSerialPostVoList;

}
