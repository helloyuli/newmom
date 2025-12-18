package com.cnatii.mom.data.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 工序库VO
 * </p>
 *
 * @author fyname
 * @since 2023-12-08
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "新增工序库VO")
public class ProcessLibPostVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    @NotBlank(message = "工序名称不能为空")
    private String processName;

    @Schema(description = "工序类别编码")
    private String categoryCode;

    @Schema(description = "机种")
    @NotBlank(message = "机种不能为空")
    private String machineType;

    @Schema(description = "机种名")
    private String machineName;

    @Schema(description = "工段")
    @NotBlank(message = "工段不能为空")
    private String workshop;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "针梭织代码")
    private String knittingCode;

    @Schema(description = "针梭织名称")
    private String knittingName;

    @Schema(description = "针布代码")
    @NotBlank(message = "针布代码不能为空")
    private String clothingTypeCode;

    @Schema(description = "针布名称")
    private String clothingTypeName;

    @Schema(description = "排流水时间:分析时间*0.7")
    private Integer drainageTime;

    @Schema(description = "分析时间")
    @NotNull(message = "分析时间不能为空")
    private Integer analysisTime;

    @Schema(description = "款式类型")
    @NotBlank(message = "款式类型不能为空")
    private String styleType;

    @Schema(description = "款式类型名")
    private String styleName;

    @Schema(description = "部件")
    @NotBlank(message = "部件不能为空")
    private String component;

    @Schema(description = "部件名")
    private String componentName;

    @Schema(description = "宽放")
    @NotNull(message = "宽放不能为空")
    private BigDecimal widthSite;

    @Schema(description = "工序等级")
    @NotBlank(message = "工序等级不能为空")
    private String processLevel;

    @Schema(description = "难度系数")
    private BigDecimal difficultyLevel;

    @Schema(description = "标准时间")
    @NotNull(message = "标准时间不能为空")
    private Integer standTime;

    @Schema(description = "工价")
    @NotNull(message = "工价不能为空")
    private BigDecimal wages;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "图片列表")
    private List<String> imageList;

    @Schema(description = "视频列表")
    private List<String> videoList;

}
