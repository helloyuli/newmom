package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 工作指令单表DTO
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
public class InstructFormQueryDto extends CommonQueryDto implements Serializable {

    private static final long serialVersionUID = 1L;
    /**
     * 租户id
     */
    private String tenantId;

    /**
     * 页码
     */
    private Integer index;

    /**
     * 每页大小
     */
    private Integer size;


    /**
     * 工作指令单主键
     */
    private String id;

    /**
     * 工作指令单主键列表
     */
    private List<String> idList;

    /**
     * 款式主键
     */
    private String styleId;


    /**
     * 款式主键
     */
    private List<String> styleIdList;

    /**
     * 精准匹配
     */
    private String eqStyleId;


    /**
     * 1 被使用,0 未使用
     */

    private Integer used;


    /**
     * 布种
     */
    private String clothSeed;
    /**
     * 精准匹配
     */
    private String eqClothSeed;

    /**
     * 工作指令单号
     */
    private String instructFormCode;
    /**
     * 精准匹配
     */
    private String eqInstructFormCode;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 款号-模糊
     */
    @QueryWrapperConfig(ignore = true)
    private String likeModelCode;

    /**
     * 品名
     */
    @QueryWrapperConfig(ignore = true)
    private String styleClassifyName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 裁次主键
     */
    @QueryWrapperConfig(ignore = true)
    private String cropPlanTimesId;

    /**
     * 季度代码
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterCode;

    /**
     * 阶段代码
     */
    @QueryWrapperConfig(ignore = true)
    private String stageCode;
}
