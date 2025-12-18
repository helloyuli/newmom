package com.cnatii.mom.common.product.dto.query;

import com.cnatii.mom.common.entity.annotation.QueryWrapperConfig;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 双周计划表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-01-06
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BiweeklyPlanQueryDto extends CommonQueryDto implements Serializable {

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
     * 双周计划主键
     */
    private String id;

    /**
     * 双周计划主键列表
     */
    private List<String> idList;

    /**
     * 车缝班组主键(产线主键)
     */
    private String hangerLineId;


    /**
     * 车缝班组主键(产线主键)
     */
    private List<String> hangerLineIdList;


    /**
     * 车缝班组code
     */
    private String hangerLineCode;
    /**
     * 精准匹配
     */
    private String eqHangerLineCode;

    /**
     * 车缝班组name
     */
    private String hangerLineName;
    /**
     * 精准匹配
     */
    private String eqHangerLineName;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    /**
     * 是否最新(0-否 1-是  默认0)
     */
    private Boolean lastStatus;

    /**
     * 按照时间查询
     */
    @QueryWrapperConfig(ignore = true)
    private List<LocalDate> plantEndTimeList;

    /**
     * 创建时间起
     */
    private LocalDate startPlantEndTime;

    /**
     * 创建时间止
     */
    private LocalDate endPlantEndTime;

    /**
     * 款号
     */
    @QueryWrapperConfig(ignore = true)
    private String modelCode;

    /**
     * 双周计划主键
     */
    @QueryWrapperConfig(ignore = true)
    private String productBiweeklyPlanId;

    /**
     * 科室code集合
     */
    @QueryWrapperConfig(ignore = true)
    private List<String> departmentCodeList;

    /**
     * 顺序号
     */
    @QueryWrapperConfig(ignore = true)
    private Integer serialNumber;

    /**
     * 部门班组id
     */
    private String deptId;


    /**
     * 部门班组id集合
     */
    private List<String> deptIdList;


}
