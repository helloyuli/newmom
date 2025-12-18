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
 * 季度数据分析中间表DTO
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
public class StatQuarterAnalysisQueryDto extends CommonQueryDto implements Serializable {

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
     * 租户编号
     */
    private String tenantId;


    /**
     * 统计日期
     */
    private LocalDate statDate;

    /**
     * 季度编码
     */
    private String quarterCode;


    /**
     * 季度名称
     */
    private String quarterName;


    /**
     * 阶段编码
     */
    private String stageCode;


    /**
     * 阶段名称
     */
    private String stageName;


    /**
     * 品牌主键
     */
    private String brandId;


    /**
     * 品牌名称
     */
    private String brandName;


    /**
     * 款式大类编码
     */
    private String styleCategoryCode;


    /**
     * 款式大类名称
     */
    private String styleCategoryName;


    /**
     * 针梭织编码
     */
    private String knitWovenCode;


    /**
     * 针梭织名称
     */
    private String knitWovenName;


    /**
     * 订单总数
     */
    private Integer totalCount;

    /**
     * 待裁剪数量
     */
    private Integer cuttingPendingCount;

    /**
     * 裁剪中数量
     */
    private Integer cuttingInProgressCount;

    /**
     * 裁剪完成数量
     */
    private Integer cuttingCompletedCount;

    /**
     * 待缝制数量
     */
    private Integer sewingPendingCount;

    /**
     * 缝制中数量
     */
    private Integer sewingInProgressCount;

    /**
     * 缝制完成数量
     */
    private Integer sewingCompletedCount;

    /**
     * 待印绣花数量
     */
    private Integer embroideryPendingCount;

    /**
     * 印绣花中数量
     */
    private Integer embroideryInProgressCount;

    /**
     * 印绣花完成数量
     */
    private Integer embroideryCompletedCount;

    /**
     * 质检通过数量
     */
    private Integer qualityPassCount;

    /**
     * 质检不通过数量
     */
    private Integer qualityFailCount;

    /**
     * 已出货数量
     */
    private Integer shippedCount;

    /**
     * 预估产能
     */
    private BigDecimal estimatedCapacity;

    /**
     * 实际产能
     */
    private BigDecimal actualCapacity;

    /**
     * 产能利用率（%）
     */
    private BigDecimal capacityUtilizationRate;

    /**
     * 阶段进度率（%）
     */
    private BigDecimal stageProgressRate;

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
