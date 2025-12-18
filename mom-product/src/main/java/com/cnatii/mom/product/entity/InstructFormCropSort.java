package com.cnatii.mom.product.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serial;
import java.io.Serializable;

/**
 * <p>
 * 工作指令单裁剪顺序信息表
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormCropSort extends TenantEntity implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 工作指令单裁剪顺序信息表
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;


    /**
     * 工作指令单序号
     */

    private Integer sort;

    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 是否培训样顺序号 0-否 1-是
     */
    private Boolean trainNextStatus;

    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 工作指令单设置主键
     */
    private String instructFormCropInfoId;


    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 颜色
     */
    private String colour;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 马克配比数
     */
    private Integer markerProp;


    /**
     * 数量
     */
    private Integer quality;

    /**
     * 历史标准数量数量
     */
    private Integer historyStandardQuality;

    /**
     * 起始编号
     */
    private Integer beginNumber;

    /**
     * 结束编号
     */
    private Integer endNumber;

    /**
     * 序号
     */
    private Integer sequenceNumber;

    /**
     * 层数
     */
    private Integer storey;


    /**
     * 1-禁用,0-启用
     */
    private Integer status;

    /**
     * 删除标识
     */
    @TableLogic
    private Boolean delFlag;


    /**
     * 顺序号的任务数分组
     */
    private Integer sequentialGrouping;


    /**
     * 计划状态 1-待排  2-已排  3-已做
     */
    private Integer planStatus;

    /**
     * plantStatus = 3 已做   双周计划id
     */
    private String productBiweeklyPlanId;
    /**
     * plantStatus = 3 已做 产线+ 时间组合 （防止查询列表反查，只是做一个展示作用）
     * AT15-2023-12-21
     */
    private String lineAndTime;

    /**
     * 双周计划导入顺序排序
     */
    private Integer biweeklyPlanSortNum;
}
