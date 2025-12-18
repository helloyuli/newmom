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
 * 款式尺寸库-关联尺码
 * </p>
 *
 * @author hcy
 * @since 2024-07-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class SizeGroupMeasure extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 款式尺码Id
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 款式尺寸库主键
     */
    private String sizeGroupId;


    /**
     * 尺码类型-字典表详情-name
     */
    private String sizeDetailName;


    /**
     * 尺码类型-字典表详情-code
     */
    private String sizeDetailCode;


    /**
     * 基础数据-尺码id
     */
    private String dataSizeId;


    /**
     * 基础数据-尺码name
     */
    private String dataSizeName;


    /**
     * 排序
     */
    private Integer sort;

    @TableLogic
    @TableField("del_flag")
    private Boolean delFlag;

}
