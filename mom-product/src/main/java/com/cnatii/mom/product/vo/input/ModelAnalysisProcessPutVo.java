package com.cnatii.mom.product.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 款式工序法分析工序表VO
 * </p>
 *
 * @author WangY
 * @since 2023-12-05
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新款式工序法分析工序表VO")
public class ModelAnalysisProcessPutVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "款式工序分析工序主键")
    @NotBlank(message = "款式工序分析工序主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式工序分析表主键")
    private String analysisId;

    @Schema(description = "工序主键")
    private String processId;

    @Schema(description = "工序代码")
    private String processCode;

    @Schema(description = "工序名称")
    private String processName;

    @Schema(description = "工序描述")
    private String processDescribe;

    @Schema(description = "工序等级")
    private String processLevel;

    @Schema(description = "工序等级名称")
    private String processLevelName;

    @Schema(description = "针梭织代码")
    private String knittingCode;

    @Schema(description = "针梭织名称")
    private String knittingName;

    @Schema(description = "针布代码")
    private String clothingTypeCode;

    @Schema(description = "针布名称")
    private String clothingTypeName;

    @Schema(description = "款式类型")
    private String styleType;

    @Schema(description = "部件")
    private String component;

    @Schema(description = "工段")
    private String workshop;

    @Schema(description = "机种")
    private String machineType;

    @Schema(description = "难度系数")
    private BigDecimal difficultyLevel;

    @Schema(description = "宽放")
    private BigDecimal widthSite;

    @Schema(description = "分析时间")
    private Integer analysisTime;

    @Schema(description = "排流水时间:分析时间*0.7")
    private Integer drainageTime;

    @Schema(description = "标准时间")
    private Integer standTime;

    @Schema(description = "工价")
    private BigDecimal wages;

    @Schema(description = "部件名称")
    private String componentName;

    @Schema(description = "工段名称")
    private String workshopName;

    @Schema(description = "机种名称")
    private String machineTypeName;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "图片列表")
    private List<String> imageList;

    @Schema(description = "视频列表")
    private List<String> videoList;

    @Schema(description = "排序序号")
    private Integer sortNumber;

    @Schema(description = "成本顺序号")
    private Integer costSortNumber;

    @Schema(description = "款式工序分析审核状态(1-待审核,2-审核通过,3-审核失败)")
    private Integer processStatus;

    @Schema(description = "异常时间")
    private Integer abnormalTime;

    @Schema(description = "测定时间")
    private Integer measureTime;

    @Schema(description = "测定件资")
    private BigDecimal measurePrice;

    @Schema(description = "异常单价")
    private BigDecimal abnormalPrice;

    @Schema(description = "秒标准工价")
    private BigDecimal secondStandTime;

    @Schema(description = "款宽放")
    private BigDecimal timeAllowance;

    @Schema(description = "订单系数")
    private BigDecimal orderCoefficient;

    @Schema(description = "工序备注")
    private String processMemo;
}
