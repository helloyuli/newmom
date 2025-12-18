package com.cnatii.mom.data.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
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
@Schema(description = "工序库VO")
public class ProcessLibGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "工序库主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "工序类别")
    private String categoryCode;

    @Schema(description = "工序类别名称")
    private String categoryName;

    @Schema(description = "工序类别Code+名称")
    private String categoryCodeName;

    @Schema(description = "机种")
    private String machineType;

    @Schema(description = "机种名")
    private String machineName;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "工段代码")
    private String workshopNo;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "针梭织代码")
    private String knittingCode;

    @Schema(description = "针梭织名称")
    private String knittingName;

    @Schema(description = "针布代码")
    private String clothingTypeCode;

    @Schema(description = "针布名称")
    private String clothingTypeName;

    @Schema(description = "排流水时间:分析时间*0.7")
    private Integer drainageTime;

    @Schema(description = "分析时间")
    private Integer analysisTime;

    @Schema(description = "款式类型")
    private String styleType;

    @Schema(description = "款式类型名")
    private String styleName;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "部件名")
    private String componentName;

    @Schema(description = "宽放")
    private BigDecimal widthSite;

    @Schema(description = "工序等级")
    private String processLevel;

    @Schema(description = "难度系数")
    private BigDecimal difficultyLevel;

    @Schema(description = "标准时间")
    private Integer standTime;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "工序等级名称")
    private String processLevelName;

    @Schema(description = "款式类型名称")
    private String styleTypeName;

    @Schema(description = "款宽放")
    private BigDecimal timeAllowance;

    @Schema(description = "订单系数")
    private BigDecimal orderCoefficient;

    @Schema(description = "异常时间")
    private Integer abnormalTime;

    @Schema(description = "测定时间")
    private Integer measureTime;

    @Schema(description = "测定件资")
    private BigDecimal measurePrice;

    @Schema(description = "异常单价")
    private BigDecimal abnormalPrice;

    @Schema(description = "秒标准工价")
    private BigDecimal secondStandPrice;

    @Schema(description = "图片列表")
    private List<String> imageList;

    @Schema(description = "视频列表")
    private List<String> videoList;
}
