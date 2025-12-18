package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

import com.cnatii.mom.common.tenant.core.TenantEntity;
import com.baomidou.mybatisplus.annotation.TableId;

/**
 * <p>
 * 工作指令单裁剪信息合并表
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructSettingCropMerge extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 顺序号的任务数分组
     */
    private Integer num;


    /**
     * 床次
     */
    private Integer bedCode;


    /**
     * 颜色/尺码
     */
    private String colouNmeasures;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 颜色
     */
    private String colour;


    /**
     * 本次计划数量
     */
    private Integer cropNum;


    /**
     * 工作指令单裁剪信息设置主键
     */
    private String instructFormCropInfoId;


    /**
     * 工作指令单主键
     */
    private String instructFormId;


    /**
     * 工作指令单裁款式设置主键
     */
    private String instructSettingSortId;


    /**
     * 唛架长度
     */
    private BigDecimal markerLength;


    /**
     * 马克配比数
     */
    private Integer markerProp;


    /**
     * 最大件数
     */
    private Integer maxNum;


    /**
     * 最小件数
     */
    private Integer minNum;


    /**
     * 裁剪数量
     */
    private Integer realityNum;


    /**
     * 顺序号的任务数分组
     */
    private Integer sequentialGrouping;


    /**
     * 序号
     */
    private Integer sort;


    /**
     * 裁剪层数
     */
    private Integer storey;

    @TableLogic
    private Boolean delFlag;

}
