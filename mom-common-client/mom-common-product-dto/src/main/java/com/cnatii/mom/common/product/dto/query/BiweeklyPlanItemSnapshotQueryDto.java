package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 双周计划明细表推送副本DTO
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BiweeklyPlanItemSnapshotQueryDto extends CommonQueryDto implements Serializable {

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
     * 双周计划明细主键
     */
    private String id;

    /**
     * 双周计划明细主键列表
     */
    private List<String> idList;


    /**
     * 双周计划主键
     */
    private String productBiweeklyPlanId;


    /**
     * 双周计划日期关联主键
     */
    private String productBiweeklyPlanDateId;


    /**
     * 关联的顺序号主键
     */
    private String instructFormCropSortId;


    /**
     * 工作指令单主键id
     */
    private String productInstructFormId;


    /**
     * 车缝班组主键(产线主键)
     */
    private String hangerLineId;


    /**
     * 车缝班组code
     */
    private String hangerLineCode;


    /**
     * 车缝班组name
     */
    private String hangerLineName;


    /**
     * 部门班组ID
     */
    private String deptId;


    /**
     * 部门班组Name
     */
    private String deptName;


    /**
     * 款式主键
     */
    private String modelId;


    /**
     * 款式code
     */
    private String modelCode;


    /**
     * 货号
     */
    private String articleNo;


    /**
     * 颜色(货号颜色)
     */
    private String colour;


    /**
     * 顺序号
     */
    private Integer serialNumber;

    /**
     * 尺码
     */
    private String measures;


    /**
     * 计划总件数
     */
    private Integer number;

    /**
     * 计划时间
     */
    private LocalDate plantTime;

    /**
     * 实际配送时间(车间配送时间)
     */
    private LocalDate realityDeliveryTime;

    /**
     * 模板配送时间(同模板配送状态)
     */
    private LocalDate templateDeliveryTime;

    /**
     * 星期 1,2..,7
     */
    private Integer week;

    /**
     * 已做状态(0-否  1-是) -- > 裁片配送至挂片站即为已做状态
     */
    private Integer completeStatus;

    /**
     * 配送状态(0-待模板配送,1-待车间配送,2-已配送)
     */
    private Boolean deliveryStatus;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
