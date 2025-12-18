package com.cnatii.mom.common.pdm.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 任务质检款式尺寸尺码表DTO
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskQualityMeasureViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    private String qualityMeasureId;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式代码
     */
    private String modelCode;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色名称
     */
    private String colorName;

    /**
     * 尺码
     */
    private String measure;
    /**
     * 尺码顺序
     */
    private Integer measureSort;

    /**
     * 尺码(序号)
     */
    private String measureAndSort;

    /**
     * 样衣编号
     */
    private String sampleNo;

    /**
     * 样衣报工人
     */
    private String seamingReportPersonId;

    /**
     * 样衣报工人name
     */
    private String seamingReportPersonName;

    /**
     * 质检报工人
     */
    private String qualityReportPersonId;

    /**
     * 质检报工人name
     */
    private String qualityReportPersonName;

    /**
     * 质检报工时间
     */
    private LocalDate qualityReportDate;

    /**
     * 打印状态(0:待打印|1:已打印)
     */
    private Boolean samplePrintStatus;

    /**
     * 备注
     */
    private String memo;

    /**
     * 创建人
     */
    private String creator;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 修改人
     */
    private String updater;

    /**
     * 修改人名称
     */
    private String updateName;

    /**
     * 修改时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 业务板块code
     */
    private String businessPieceId;
    /**
     * 业务板块名称
     */
    private String businessPieceName;
    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenDictionaryDetailCode;

    /**
     * 针梭织-字典表详情-name
     */
    private String knitWovenDictionaryDetailName;

    /**
     * 套装标识单个
     */
    private String suit;

}
