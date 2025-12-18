package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import com.cnatii.mom.common.enums.common.QueryWrapperEnum;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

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
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
public class InstructFormCropSortQueryDto extends CommonQueryDto implements Serializable {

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
     * 双周计划导入顺序排序
     */
    private Integer biweeklyPlanSortNum;

    /**
     * 工作指令单裁剪顺序信息表
     */
    private String id;

    /**
     * 工作指令单裁剪顺序信息表列表
     */
    private List<String> idList;


    /**
     * 工作指令单序号
     */

    private Integer sort;


    /**
     * 指令单id列表
     */
    private List<String> instructFormIdList;


    /**
     * 款式主键
     */
    @QueryWrapperConfig(field = "model_id", queryWrapperEnum = QueryWrapperEnum.EQ)
    private String styleId;

    /**
     * 租户号
     */
    private String tenantId;

    /**
     * 工作指令单主键
     */
    private String instructFormId;
    /**
     * 精准匹配
     */
    private String eqInstructFormId;

    /**
     * 精准匹配
     */
    @QueryWrapperConfig(ignore = true)
    private String eqInstructFormCropInfoId;


    /**
     * 款式主键
     */
    private String modelId;

    @QueryWrapperConfig(field = "model_id", queryWrapperEnum = QueryWrapperEnum.IN)
    private List<String> modelIdList;
    /**
     * 精准匹配
     */
    private String eqModelId;

    /**
     * 款号
     */
    private String modelCode;

    /**
     * 模糊匹配款哈
     */
    @QueryWrapperConfig(ignore = true)
    private String likeModelCode;

    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 是否培训样顺序号 0-否 1-是
     */
    private Boolean trainNextStatus;

    /**
     * 批量顺序号
     */
    private List<Integer> serialNumberList;
    @QueryWrapperConfig(ignore = true)
    private List<Integer> notInSerialNumberList;

    /**
     * 货号
     */
    private String articleNo;
    /**
     * 货号列表
     */
    private List<String> articleNoList;
    /**
     * 精准匹配
     */
    private String eqArticleNo;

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
     * 起始编号
     */
    @QueryWrapperConfig(field = "sequence_number", queryWrapperEnum = QueryWrapperEnum.GE)
    private Integer beginNumber;

    /**
     * 结束编号
     */
    @QueryWrapperConfig(field = "sequence_number", queryWrapperEnum = QueryWrapperEnum.LE)
    private Integer endNumber;

    /**
     * 序号
     */
    private Integer sequenceNumber;

    /**
     * 启用禁用
     */
    private Integer status;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;


    /**
     * 计划状态 1-待排  2-已排  3-已做
     */
    private Integer planStatus;


    /**
     * 计划状态 1-待排  2-已排  3-已做
     */
    private List<Integer> planStatusList;


    /**
     * 套装标识(T1  T2)
     */
    @QueryWrapperConfig(ignore = true)
    private String suit;

    /**
     * 审核状态（双周计划）
      */
    @QueryWrapperConfig(ignore = true)
    private Boolean reportExamineStatus;

    /**
     * 季度-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String quarterDictionaryDetailCode;

    /**
     * 阶段-字典表详情-code
     */
    @QueryWrapperConfig(ignore = true)
    private String stageDictionaryDetailCode;

    /**
     * 车间配送日期列表
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> realityDeliveryTimeList;


}
