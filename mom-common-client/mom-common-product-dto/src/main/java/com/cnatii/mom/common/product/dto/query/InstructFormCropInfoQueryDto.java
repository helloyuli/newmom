package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.entity.vo.CommonQueryVo;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormCropInfoQueryDto extends CommonQueryDto implements Serializable {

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
     * 工作指令单裁剪信息设置表主键
     */
    private String id;

    /**
     * 工作指令单裁剪信息设置表主键列表
     */
    private List<String> idList;

    /**
     * 工作指令单主键
     */
    private String instructFormId;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 工作指令单款式设置主键
     */
    private String instructSettingSortId;


    /**
     * 精准匹配
     */
    private String eqInstructSettingSortId;

    /**
     * 床次
     */
    private Integer bedCode;

    /**
     * 颜色
     */
    private String colour;
    /**
     * 精准匹配
     */
    private String eqColour;

    /**
     * 尺码
     */
    private String measures;
    /**
     * 精准匹配
     */
    private String eqMeasures;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

    /**
     * 本次计划数量
     */
    private Integer cropNum;

    /**
     * 马克配比数
     */
    private Integer markerProp;

    /**
     * 唛架长度
     */
    private Integer markerLength;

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
    private Boolean status;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;
}
