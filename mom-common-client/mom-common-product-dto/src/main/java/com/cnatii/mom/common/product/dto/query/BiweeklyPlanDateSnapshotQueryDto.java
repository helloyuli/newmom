package com.cnatii.mom.common.product.dto.query;

import lombok.Data;
import lombok.Builder;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.cnatii.mom.common.entity.dto.CommonQueryDto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * <p>
 * 双周计划日期关联表推送副本DTO
 * </p>
 *
 * @author lfh
 * @since 2025-03-16
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class BiweeklyPlanDateSnapshotQueryDto extends CommonQueryDto implements Serializable {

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
     * 日期计划总件数
     */
    private Integer datePlantNumber;

    /**
     * 日期计划总件数
     */
    private Integer targetNumber;

    /**
     * 计划时间
     */
    private LocalDate plantTime;

    /**
     * 星期 1,2..,7
     */
    private Integer week;

    /**
     * 部门id
     */
    private String deptId;


    /**
     * 创建时间起
     */
    private LocalDateTime startCreateTime;

    /**
     * 创建时间止
     */
    private LocalDateTime endCreateTime;

}
