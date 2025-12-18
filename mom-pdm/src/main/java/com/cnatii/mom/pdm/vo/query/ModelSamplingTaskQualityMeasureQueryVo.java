package com.cnatii.mom.pdm.vo.query;

import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;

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
@Schema(description = "任务质检款式尺寸尺码表VO")
public class ModelSamplingTaskQualityMeasureQueryVo extends CommonQueryVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "页码(分页查询必传)")
    private Integer index;

    @Schema(description = "每页大小(分页查询必传)")
    private Integer size;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "主键列表")
    private List<String> idList;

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

    @Schema(description = "颜色名称")
    private String colorName;

    @Schema(description = "样衣编号")
    private String sampleNo;

    @Schema(description = "样衣编号列表")
    private List<String> sampleNoList;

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

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "创建时间起", example = "2021-08-20 11:48:44")
    private LocalDateTime startCreateTime;

    @Schema(description = "创建时间止", example = "2025-08-20 11:48:53")
    private LocalDateTime endCreateTime;

    @Schema(description = " 品类主键名称")
    private String styleClassifyName;

    @Schema(description = "基础数据品牌-主键")
    private String brandId;
    private List<String> brandIdList;


    @Schema(description = "季度-字典表详情-code")
    private String quarterDictionaryDetailCode;
    @Schema(description = "基础数据品牌-主键")
    private List<String> quarterDictionaryDetailCodeList;

    @Schema(description = "阶段-字典表详情-code")
    private String stageDictionaryDetailCode;
    private List<String> stageDictionaryDetailCodeList;

    @Schema(description = "查询时间区间")
    private List<String> createTimeList;

    @Schema(description = "基础数据业务板块-主键")
    private String businessPieceId;

    @Schema(description = "针梭织-字典表详情-code")
    private String knitWovenCode;

}
