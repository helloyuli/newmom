package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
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
@Schema(description = "任务质检款式尺寸尺码表VO")
public class ModelSamplingTaskQualityMeasureGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键")
    private String qualityMeasureId;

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

    @Schema(description = "样衣报工人name")
    private String seamingReportPersonName;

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

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;


    @Schema(description = "跟单人")
    private String merchandiser;

    @Schema(description = "规格表上下装组装  规格表(上下装)")
    private String udClothingNameJoint;

    @Schema(description = "样衣尺寸规格列表")
    List<ModelSamplingTaskQualityMeasureDetailGetVo> qualityMeasureDetailList;

    @Schema(description = "套装标识单个")
    private String suit;
}
