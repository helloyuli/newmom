package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 任务质检款式尺寸尺码表
 * </p>
 *
 * @author hcy
 * @since 2025-06-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelSamplingTaskQualityMeasure extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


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
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


    /**
     * 品类主键名称
     */
    private String styleClassifyName;

    /**
     * 基础数据品牌-主键
     */
    private String brandId;

    /**
     * 季度-字典表详情-code
     */
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    private String stageDictionaryDetailCode;

    /**
     * 业务板块-字典表详情-code
     */
    private String businessPieceId;

    /**
     * 针梭织-字典表详情-code
     */
    private String knitWovenCode;

    /**
     * 套装标识单个
     */
    private String suit;

}
