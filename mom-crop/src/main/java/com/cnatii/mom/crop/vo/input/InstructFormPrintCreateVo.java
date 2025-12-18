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
import java.time.LocalDateTime;
import java.util.List;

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
@Schema(description = "菲票创建VO")
public class InstructFormPrintCreateVo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 裁剪任务单主键
     */
    @Schema(description = "裁剪任务单主键")
    @NotBlank(message = "裁剪任务单主键不能为空")
    private String instructFormId;

    @Schema(description = "裁剪任务单分配id")
    private String cropInstructFormAllocationId;
    @Schema(description = "拉布详情id")
    private String spreaderDetailId;

    /**
     * 床次不能为空
     */
    @Schema(description = "拉布床次信息")
    @NotNull(message = "床次不能为空")
    private Integer bedNumber;

    /**
     * 裁剪计划裁次主键
     */
    private String cropPlanTimesId;
    /**
     * 裁次
     */
    private Integer cropTimes;


    /**
     * 计划拉布层数
     */
    private Integer plannedStorey;
    /**
     * 实际拉布层数
     */
    private Integer spreaderStorey;





    /**
     * 0小包,1大包 2-卷包
     */
    private Integer printType;

    /**
     * 创建菲票类型  1-大小菲票   2-卷包菲票
     */
    private Integer buttonPrintType;


    /**
     * 菲票国家名称拼接
     */
    private String countryNameJoint;

    /**
     * 菲票国家code拼接
     */
    private String countryCodeJoint;

    /**
     * 国家id拼接
     */
    private String countryIdJoint;

    /**
     * 加工方案流向临时字段
     */
    private String flowDirection;
}
