package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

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
public class InstructSettingCropMergeQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 主键
     */
    private String id;

    /**
     * 主键列表
     */
    private List<String> idList;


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
     * 裁剪层数
     */
    private Integer storey;

    /**
     * 删除标识
     */
    private Boolean delFlag;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
