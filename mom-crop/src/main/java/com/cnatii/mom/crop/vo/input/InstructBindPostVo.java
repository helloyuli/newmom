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
 * 裁剪拉布菲票B布种绑定记录VO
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
@Schema(description = "新增裁剪拉布菲票B布种绑定记录VO")
public class InstructBindPostVo implements Serializable {

    private static final long serialVersionUID = 1L;

//    @Schema(description = "租户id")
//    @NotBlank(message = "租户id不能为空")
//    private String tenantId;

    @Schema(description = "裁剪任务单主键")
    @NotBlank(message = "裁剪任务单主键不能为空")
    private String instructFormId;


    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;

    @Schema(description = "裁剪计划主键")
    @NotBlank(message = "裁剪计划主键不能为空")
    private String cropPlanId;

    @Schema(description = "裁剪计划裁次表主键")
    @NotBlank(message = "裁剪计划裁次表主键不能为空")
    private String cropPlanTimesId;

    @Schema(description = "拉布主键")
    @NotBlank(message = "拉布主键不能为空")
    private String spreaderDetailId;

    @Schema(description = "拉布床次")
    @NotNull(message = "拉布床次不能为空")
    private Integer bedNum;

    /**
     * 绑定尺码详情
     */
    @Schema(description = "绑定尺码详情")
    private List<InstructBindDetailPostVo> instructBindDetailPostVoList;

    @Schema(description = "创建菲票类型  1-大小菲票   2-卷包菲票")
    private Integer buttonPrintType;


    @Schema(description = "布种")
    private String partCode;
}
