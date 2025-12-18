package com.cnatii.mom.common.product.dto.view;

import lombok.Builder;
import lombok.Data;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 工作指令单裁剪信息合并表DTO
 * </p>
 *
 * @author lfh
 * @since 2025-06-05
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class InstructSettingCropMergeViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户号
     */
    private String tenantId;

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

    /**
     * 创建人
     */
    private String creator;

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

}
