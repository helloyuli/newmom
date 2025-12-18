package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

/**
 * <p>
 * 工作指令单裁剪信息设置表
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormCropInfo extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID=1L;

    /**
     * 工作指令单裁剪信息设置表主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 工作指令单款式设置主键
     */
    private String instructSettingSortId;


    /**
     * 床次
     */
    private Integer bedCode;


    /**
     * 序号
     */
    private Integer sort;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 尺码
     */
    private String measures;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 本次计划数量
     */
    private Integer cropNum;


    /**
     * 裁剪数量
     */
    private Integer realityNum;

    /**
     * 马克配比数
     */
    private Integer markerProp;

    /**
     * 唛架长度
     */
    private BigDecimal markerLength;

    /**
     * 裁剪层数
     */
    private Integer storey;

    /**
     * 最大件数
     */
    private Integer maxNum;

    /**
     * 最小件数
     */
    private Integer minNum;

    /**
     * 1-禁用,0-启用
     */
    private Integer status;

    /**
     * 1-已排计划,0-未排计划
     */
    private Integer produceStatus;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


    /**
     * 顺序号的任务数分组
     */
    private Integer sequentialGrouping;
}
