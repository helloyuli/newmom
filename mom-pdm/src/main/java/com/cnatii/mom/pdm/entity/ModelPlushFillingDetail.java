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
 * 款式详情充绒明细表
 * </p>
 *
 * @author hcy
 * @since 2024-07-03
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class ModelPlushFillingDetail extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式详情充绒主键
     */
    private String plushFillingId;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式代码
     */
    private String modelCode;


    /**
     * 尺码
     */
    private String measure;


    /**
     * 尺码数据
     */
    private String measureData;
    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

    /**
     * 尺码总面积
     */
    @TableField(updateStrategy = FieldStrategy.IGNORED)
    private BigDecimal sizeTotalArea;

    /**
     * 尺码充绒量
     */
    private BigDecimal sizeFillingAmount;

    /**
     * 尺码充绒用量
     */
    private BigDecimal sizeFillingAmountUsage;
}
