package com.cnatii.mom.crop.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 菲票打印卷包绑定表VO
 * </p>
 *
 * @author hcy
 * @since 2024-03-23
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增菲票打印卷包绑定表VO")
public class InstructFormClothBindPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪任务id")
//    @NotBlank(message = "裁剪任务id不能为空")
    private String instructFormId;



    @Schema(description = "关联拉布详情主键")
//    @NotBlank(message = "关联拉布详情主键不能为空")
    private String instructSpreaderDetailId;


    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;


    @Schema(description = "款式id")
//    @NotBlank(message = "款式id不能为空")
    private String modelId;

    @Schema(description = "裁剪计划裁次主键")
//    @NotBlank(message = "裁剪计划裁次主键不能为空")
    private String cropPlanTimesId;

    @Schema(description = "床次")
//    @NotNull(message = "床次不能为空")
    private Integer bedNumber;

    @Schema(description = "尺码")
//    @NotBlank(message = "尺码不能为空")
    private String measures;


    @Schema(description = "顺序号")
    private Integer nextId;

    @Schema(description = "件数")
//    @NotNull(message = "件数不能为空")
    private Integer number;


    @Schema(description = "件份")
//    @NotNull(message = "件数不能为空")
    private Integer pgNumber;

//    @Schema(description = "包次")
////    @NotBlank(message = "包次不能为空")
//    private String piecesCopy;


    @Schema(description = "菲票编号")
//    @NotBlank(message = "菲票编号不能为空")
    private String code;

    @Schema(description = "绑定列表")
    private List<InstructFormClothBindPostVo> instructFormClothBindList;


}
