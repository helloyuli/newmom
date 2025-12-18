package com.cnatii.mom.common.pdm.dto.modify;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.math.BigDecimal;

/**
 * <p>
 * 任务质检款式尺寸详情表DTO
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
public class ModelSamplingTaskQualityMeasureDetailModifyDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 是否跳过自动填充数据（更新人，更新时间等）
     */
    private Boolean isAutoFill;
    /**
     * 是否自动填充数据（更新人，更新时间等）-特殊情况(无登录)
     */
    private Boolean isAutoFillSpecial;

    /**
     * 主键
     */
    private String id;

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
     * 差值状态(0:减|1:加)
     */
    private Boolean diffStatus;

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
     * 实际测量尺码数据
     */
    private String actualSizeData;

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

}
