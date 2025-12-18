package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
public class ModelSamplingTaskQualityMeasureGetNewVo implements Serializable {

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

    @Schema(description = "货号")
    private String articleNo;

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
    private String samplePrintStatusName;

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

    @Schema(description = "品名")
    private String styleClassifyName;

    @Schema(description = "品牌")
    private String brandName;

    @Schema(description = "季度")
    private String quarterDictionaryDetailName;

    @Schema(description = "阶段")
    private String stageDictionaryDetailName;

    @Schema(description = "颜色名称")
    private String colorName;

    @Schema(description = "前端按钮：0-不显示“打印填充信息”按钮 1-显示“打印填充信息”按钮 ")
    private String btnsStatus;

    @Schema(description = "业务板块code")
    private String businessPieceId;

    @Schema(description = "业务板块名称")
    private String businessPieceName;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenDictionaryDetailCode;

    @Schema(description = "针梭织-字典表详情-name")
    private String knitWovenDictionaryDetailName;

    @Schema(description = "产品线")
    private String productLine;

    @Schema(description = "套装标识单个")
    private String suit;
}
