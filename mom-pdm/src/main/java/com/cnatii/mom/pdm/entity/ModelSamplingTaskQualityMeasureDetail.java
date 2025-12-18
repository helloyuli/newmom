package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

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
 * 任务质检款式尺寸详情表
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
public class ModelSamplingTaskQualityMeasureDetail extends TenantEntity implements Serializable {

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
     * 打样任务id
     */
    private String qualityMeasureId;


    /**
     * 款式尺寸主键
     */
    private String modelSizeGroupId;


    /**
     * 部位代码
     */
    private String partCode;


    /**
     * 部位名称
     */
    private String partName;


    /**
     * 标准要求尺寸
     */
    private String standardSizeData;


    /**
     * 尺码
     */
    private String measure;

    /**
     * 度量方法
     */
    private String measurementMethhod;


    /**
     * 规格单位
     */
    private String specificationUnit;


    /**
     * 公差
     */
    private String tolerance;

    /**
     * 差值状态(0:减|1:加)
     */
    private Boolean diffStatus;

    /**
     * 实际测量尺码数据
     */
    private String actualSizeData;


    /**
     * 备注
     */
    private String memo;

    @TableLogic
    private Boolean delFlag;

}
