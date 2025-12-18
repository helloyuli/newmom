package com.cnatii.mom.pdm.vo.input;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 任务质检款式尺寸尺码表VO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "更新任务质检款式尺寸尺码表VO")
public class ModelSamplingTaskQualityMeasurePutVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
//    @NotBlank(message = "主键不能为空")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "尺码顺序")
    private Integer measureSort;

    @Schema(description = "尺码(序号)")
    private String measureAndSort;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "颜色名称")
    private String colorName;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "样衣报工人")
    private String seamingReportPersonId;

    @Schema(description = "样衣报工人集合")
    private List<String> seamingReportPersonIdList;

    @Schema(description = "样衣报工人name")
    private String seamingReportPersonName;
    @Schema(description = "样衣报工人name集合")
    private List<String> seamingReportPersonNameList;

    @Schema(description = "质检报工人")
    private String qualityReportPersonId;

    @Schema(description = "质检报工人name")
    private String qualityReportPersonName;

    @Schema(description = "质检报工时间")
    private LocalDate qualityReportDate;

    @Schema(description = "打印状态(0:待打印|1:已打印)")
    private Boolean samplePrintStatus;

    @Schema(description = "备注")
    private String memo;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "尺码规格保存列表")
    private List<ModelSamplingTaskQualityMeasureDetailPutVo> qualityMeasureDetailList;

    @Schema(description = "报工数量")
    private Integer reportNum;

    @Schema(description = "套装标识单个")
    private String suit;

    @Schema(description = "套装标识单个列表")
    private List<String> suitList;
}
