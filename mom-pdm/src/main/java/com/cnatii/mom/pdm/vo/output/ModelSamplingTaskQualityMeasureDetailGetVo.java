package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 任务质检款式尺寸详情表VO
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
@Schema(description = "任务质检款式尺寸详情表VO")
public class ModelSamplingTaskQualityMeasureDetailGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String key;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户号")
    private String tenantId;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式代码")
    private String modelCode;

    @Schema(description = "打样任务id")
    private String sampleingTaskId;

    @Schema(description = "打样任务id")
    private String qualityMeasureId;

    @Schema(description = "款式尺寸主键")
    private String modelSizeGroupId;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "部位名称")
    private String partName;

    @Schema(description = "标准要求尺寸")
    private String standardSizeData;

    @Schema(description = "尺码")
    private String measure;

    @Schema(description = "度量方法")
    private String measurementMethhod;

    @Schema(description = "规格单位")
    private String specificationUnit;

    @Schema(description = "公差")
    private String tolerance;


    @Schema(description = "实际测量尺码数据")
    private String actualSizeData;

    @Schema(description = "差值状态(0:减|1:加)")
    private Boolean diffStatus;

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


}
