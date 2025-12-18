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
 * 双周计划日期关联表DTO
 * </p>
 *
 * @author hcy
 * @since 2024-01-17
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BiweeklyPlanDateQueryDto extends CommonQueryDto implements Serializable {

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
     * 双周计划主键列表
     */
    private List<String> productBiweeklyPlanIdList;
    /**
     * 精准匹配
     */
    private String eqProductBiweeklyPlanId;

    /**
     * 日期计划总件数
     */
    private Integer datePlantNumber;

    /**
     * 计划时间
     */
    private LocalDate plantTime;

    /**
     * 创建时间起
     */
    private LocalDate startPlantTime;

    /**
     * 创建时间止
     */
    private LocalDate endPlantTime;
    private List<LocalDate> plantTimeList;

    /**
     * 星期 1,2..,7
     */
    private Integer week;

    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

    private String deptId;

    /**
     * 组别主键
     */
    @QueryWrapperConfig(ignore = true)
    private Boolean isNullDeptId;
}
