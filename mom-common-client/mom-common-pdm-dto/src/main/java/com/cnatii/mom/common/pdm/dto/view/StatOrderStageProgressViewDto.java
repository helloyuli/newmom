package com.cnatii.mom.common.pdm.dto.view;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 订单阶段进度中间表DTO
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
public class StatOrderStageProgressViewDto implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private String id;

    /**
     * 租户编号
     */
    private String tenantId;

    /**
     * 统计日期
     */
    private LocalDate statDate;

    /**
     * 打样任务主键
     */
    private String samplingTaskId;

    /**
     * 打样任务单号
     */
    private String samplingTaskNo;

    /**
     * 款式主键
     */
    private String modelId;

    /**
     * 款式编号
     */
    private String modelCode;

    /**
     * 货号
     */
    private String articleNo;

    /**
     * 品牌主键
     */
    private String brandId;

    /**
     * 品牌名称
     */
    private String brandName;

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
     * 品类名称
     */
    private String styleClassifyName;

    /**
     * 系列名称
     */
    private String seriesName;

    /**
     * 产品线
     */
    private String productLine;

    /**
     * 打样状态（0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣）
     */
    private Byte samplingStatus;

    /**
     * 打样状态名称
     */
    private String samplingStatusName;

    /**
     * 当前流程节点
     */
    private String currentProcessNode;

    /**
     * 当前流程名称
     */
    private String currentProcessName;

    /**
     * 齐套状态（0-待齐套,1-已齐套）
     */
    private Byte kittingStatus;

    /**
     * 面料状态（0-待齐套,1-已齐套）
     */
    private Byte fabricStatus;

    /**
     * 辅料状态（0-待齐套,1-已齐套）
     */
    private Byte accessoriesStatus;

    /**
     * 排产状态（0-未排产,1-已排产）
     */
    private Byte schedulingStatus;

    /**
     * 是否急单（0-否,1-是）
     */
    private Byte urgentSign;

    /**
     * 排版进度：√已完成, .待完成, 未分配
     */
    private String layoutProgress;

    /**
     * 排版进度状态：1-正常 2-延期 3-超期
     */
    private Byte layoutProgressStatus;

    /**
     * 唛架进度：√已完成, .待完成, 未分配
     */
    private String markerProgress;

    /**
     * 唛架进度状态：1-正常 2-延期 3-超期
     */
    private Byte markerProgressStatus;

    /**
     * 物料进度：√已完成, .待完成, 未分配
     */
    private String materialProgress;

    /**
     * 物料进度状态：1-正常 2-延期 3-超期
     */
    private Byte materialProgressStatus;

    /**
     * 裁剪进度：√已完成, .待完成, 未分配
     */
    private String cuttingProgress;

    /**
     * 裁剪进度状态：1-正常 2-延期 3-超期
     */
    private Byte cuttingProgressStatus;

    /**
     * 印绣花进度：√已完成, .待完成, 未分配
     */
    private String embroideryProgress;

    /**
     * 印绣花进度状态：1-正常 2-延期 3-超期
     */
    private Byte embroideryProgressStatus;

    /**
     * 缝制进度：√已完成, .待完成, 未分配
     */
    private String sewingProgress;

    /**
     * 缝制进度状态：1-正常 2-延期 3-超期
     */
    private Byte sewingProgressStatus;

    /**
     * 打版确认日期
     */
    private LocalDateTime patternConfirmDate;

    /**
     * 唛架确认日期
     */
    private LocalDateTime markerMakerConfirmDate;

    /**
     * 裁剪完成日期
     */
    private LocalDateTime cropCompleteDate;

    /**
     * 车缝开始日期
     */
    private LocalDateTime sewingStartDate;

    /**
     * 车缝完成日期
     */
    private LocalDateTime sewingEndDate;

    /**
     * 出货日期
     */
    private LocalDateTime shipmentDate;

    /**
     * 距交期天数（负数为逾期）
     */
    private Integer daysToDelivery;

    /**
     * 是否逾期（0-否,1-是）
     */
    private Byte isOverdue;

    /**
     * 逾期天数
     */
    private Integer overdueDays;

    /**
     * 流程总数
     */
    private Integer totalProcessCount;

    /**
     * 完成流程数
     */
    private Integer completedProcessCount;

    /**
     * 整体进度率（%）
     */
    private BigDecimal overallProgressRate;

    /**
     * 跟单员ID
     */
    private String merchandiserId;

    /**
     * 跟单员名称
     */
    private String merchandiserName;

    /**
     * 版师ID
     */
    private String patternMakerId;

    /**
     * 版师名称
     */
    private String patternMakerName;

    /**
     * 唛架师ID
     */
    private String markerMakerId;

    /**
     * 唛架师名称
     */
    private String markerMakerName;

    /**
     * 创建者
     */
    private String creator;

    /**
     * 创建者名称
     */
    private String createName;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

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

}
