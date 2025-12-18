package com.cnatii.mom.pdm.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * <p>
 * 订单阶段进度中间表VO
 * </p>
 *
 * @author hucj
 * @since 2025-12-04
 */
@Data
@Accessors(chain = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "订单阶段进度中间表VO")
public class StatOrderStageProgressGetVo implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键")
    private String id;

    @Schema(description = "租户编号")
    private String tenantId;

    @Schema(description = "统计日期")
    private LocalDate statDate;

    @Schema(description = "打样任务主键")
    private String samplingTaskId;

    @Schema(description = "打样任务单号")
    private String samplingTaskNo;

    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "款式编号")
    private String modelCode;

    @Schema(description = "季度编码")
    private String quarterCode;

    @Schema(description = "季度名称")
    private String quarterName;

    @Schema(description = "阶段编码")
    private String stageCode;

    @Schema(description = "阶段名称")
    private String stageName;

    @Schema(description = "打样状态（0-欠纸样,1-待裁剪,2-生产中,3-已完成,4-待上衣）")
    private Byte samplingStatus;

    @Schema(description = "是否急单（0-否,1-是）")
    private Byte urgentSign;

    @Schema(description = "排版进度：√已完成, .待完成, 未分配")
    private String layoutProgress;

    @Schema(description = "排版进度状态：1-正常 2-延期 3-超期")
    private Byte layoutProgressStatus;

    @Schema(description = "唛架进度：√已完成, .待完成, 未分配")
    private String markerProgress;

    @Schema(description = "唛架进度状态：1-正常 2-延期 3-超期")
    private Byte markerProgressStatus;

    @Schema(description = "物料进度：√已完成, .待完成, 未分配")
    private String materialProgress;

    @Schema(description = "物料进度状态：1-正常 2-延期 3-超期")
    private Byte materialProgressStatus;

    @Schema(description = "裁剪进度：√已完成, .待完成, 未分配")
    private String cuttingProgress;

    @Schema(description = "裁剪进度状态：1-正常 2-延期 3-超期")
    private Byte cuttingProgressStatus;

    @Schema(description = "印绣花进度：√已完成, .待完成, 未分配")
    private String embroideryProgress;

    @Schema(description = "印绣花进度状态：1-正常 2-延期 3-超期")
    private Byte embroideryProgressStatus;

    @Schema(description = "缝制进度：√已完成, .待完成, 未分配")
    private String sewingProgress;

    @Schema(description = "缝制进度状态：1-正常 2-延期 3-超期")
    private Byte sewingProgressStatus;

    @Schema(description = "创建者")
    private String creator;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "更新者")
    private String updater;

    @Schema(description = "更新时间")
    private LocalDateTime updateTime;

}
