package com.cnatii.mom.common.product.dto.add;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 工作指令单裁剪信息设置表DTO
 * </p>
 *
 * @author fyname
 * @since 2023-09-26
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructFormCropInfoAddDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 工作指令单主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 工作指令单主键
     */
    private String instructFormId;

    /**
     * 工作指令单款式设置主键
     */
    private String instructSettingSortId;

    /**
     * 1 已发布 0 待发布 2 草稿
     */
    private Integer produceStatus;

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
}
