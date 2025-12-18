package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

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
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 打样管理样衣质检报工表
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
public class ModelSamplingTaskClothingReport extends TenantEntity implements Serializable {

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
     * 打样任务id
     */
    private String sampleingTaskId;


    /**
     * 报工人id
     */
    private String reportPersonId;


    /**
     * 报工人名称
     */
    private String reportPersonName;


    /**
     * 报工数量
     */
    private Integer reportNum;


    /**
     * 报工日期
     */
    private LocalDate reportDate;


    /**
     * 报工备注
     */
    private String memo;


}
