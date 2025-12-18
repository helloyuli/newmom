package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDate;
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
 * 打样管理样衣质检返工表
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
public class ModelSamplingTaskQuality extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式id
     */
    private String modelId;


    /**
     * 款式编码
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 色域信息
     */
    private String colourDetails;

    /**
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 部位
     */
    private String partName;


    /**
     * 部位编码
     */
    private String partCode;


    /**
     * 疵点
     */
    private String defectName;


    /**
     * 疵点编码
     */
    private String defectCode;


    /**
     * 备注
     */
    private String memo;


    /**
     * 质检返工时间
     */
    private LocalDate qualityTime;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;

    /**
     * 套装标识单个
     */
    private String suit;

}
