package com.cnatii.mom.common.pdm.dto.query;

import com.cnatii.mom.common.entity.dto.CommonQueryDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 研发年度统计中间表DTO
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@Accessors(chain = true)
@Builder
public class StatAnnualStatisticsQueryDto extends CommonQueryDto implements Serializable {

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
     * 主键（雪花算法）
     */
    private String id;

    /**
     * 主键（雪花算法）列表
     */
    private List<String> idList;

    /**
     * 租户编号
     */
    private String tenantId;


    /**
     * 统计日期（每日快照）
     */
    private LocalDate statDate;

    /**
     * 统计年份
     */
    private Integer statYear;

    /**
     * 品牌主键
     */
    private String brandId;


    /**
     * 品牌名称（冗余）
     */
    private String brandName;


    /**
     * 季度编码
     */
    private String quarterCode;


    /**
     * 季度名称（冗余）
     */
    private String quarterName;


    /**
     * 阶段编码
     */
    private String stageCode;


    /**
     * 阶段名称（冗余）
     */
    private String stageName;


    /**
     * 开发订单总数
     */
    private Integer totalOrderCount;

    /**
     * 已完成订单数
     */
    private Integer completedOrderCount;

    /**
     * 进行中订单数
     */
    private Integer inProgressOrderCount;

    /**
     * 待开始订单数
     */
    private Integer pendingOrderCount;

    /**
     * 急单数量
     */
    private Integer urgentOrderCount;

    /**
     * 追单数量
     */
    private Integer chaseOrderCount;

    /**
     * 复版订单数
     */
    private Integer repeatOrderCount;

    /**
     * 按时完成数
     */
    private Integer onTimeCompletionCount;

    /**
     * 延期数量
     */
    private Integer delayedCount;

    /**
     * 按时完成率（%）
     */
    private BigDecimal onTimeRate;

    /**
     * 样衣总数
     */
    private Integer totalSampleCount;

    /**
     * 已完成样衣数
     */
    private Integer completedSampleCount;

    /**
     * 平均开发天数
     */
    private BigDecimal avgDevDays;

    /**
     * 创建者
     */
    private String creator;


    /**
     * 创建者名称
     */
    private String createName;


    /**
     * 更新者
     */
    private String updater;


    /**
     * 更新者名称
     */
    private String updateName;


    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    /**
     * 删除标识（0-正常,1-删除）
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
