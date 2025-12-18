package com.cnatii.mom.pdm.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.cnatii.mom.common.tenant.core.TenantEntity;
import lombok.*;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * <p>
 * 订单阶段进度中间表
 * 用途：记录每个开发订单在各阶段的进度状态
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@Builder
@TableName("pdm_stat_order_stage_progress")
public class StatOrderStageProgress extends TenantEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private String id;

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
     * 打样状态（0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣）
     */
    private Byte samplingStatus;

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

}