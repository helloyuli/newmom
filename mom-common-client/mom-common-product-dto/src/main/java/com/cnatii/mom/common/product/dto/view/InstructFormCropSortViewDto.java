package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 工作指令单裁剪顺序信息表DTO
 * </p>
 *
 * @author fyname
 * @since 2023-09-22
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormCropSortViewDto implements Serializable {

    private static final long serialVersionUID=1L;

    /**
     * 工作指令单裁剪顺序信息表
     */
    private String id;

    /**
     * 工作指令单序号
     */

    private Integer sort;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 套装标识单个
     */
    private String suit;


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
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 是否培训样顺序号 0-否 1-是
     */
    private Boolean trainNextStatus;

    /**
     * 数量
     */
    private Integer quality;

    /**
     * 起始编号
     */
    private Integer beginNumber;

    /**
     * 结束编号
     */
    private Integer endNumber;

    /**
     * 层数
     */
    private Integer storey;

    /**
     * 创建人名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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
     * 工作指令单设置主键
     */
    private String instructFormCropInfoId;

    /**
     * 款式id
     */
    private String modelId;

    private String modelCode;


    /**
     * 双周计划导入顺序排序
     */
    private Integer biweeklyPlanSortNum;

    /**
     * 实际配送时间(车间配送时间)
     */
    private LocalDate realityDeliveryTime;
}
