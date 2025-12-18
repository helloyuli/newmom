package com.cnatii.mom.common.product.dto.modify;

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
public class InstructFormCropSortModifyDto implements Serializable {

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
     * 层数
     */
    private Integer storey;

    /**
     * 状态
     */
    private Integer status;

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
}
