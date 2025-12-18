package com.cnatii.mom.product.vo.output;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;


import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * <p>
 * 裁剪计划裁次详情表VO
 * </p>
 *
 * @author WangY
 * @since 2023-10-10
 */
@Data
@Accessors(chain = true)
@Builder
@Schema(description = "裁剪计划裁次详情表VO")
@NoArgsConstructor
@AllArgsConstructor
public class CropPlanTimesDetailGetVo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "裁剪计划裁次详情表主键")
    private String id;

    @Schema(description = "裁剪计划主键")
    private String cropPlanId;

    @Schema(description = "裁剪计划裁次表主键")
    private String cropPlanTimesId;

    @Schema(description = "裁次")
    private Integer cropTimes;


    @Schema(description = "款式主键")
    private String modelId;

    @Schema(description = "货号")
    private String articleNo;

    @Schema(description = "部位代码")
    private String partCode;

    @Schema(description = "尺码")
    private String measures;

    @Schema(description = "接图张数")
    private Integer imageNum;

    @Schema(description = "唛架配比")
    private Integer sizeMarker;

    @Schema(description = "创建人")
    private String creator;

    @Schema(description = "创建人名称")
    private String createName;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "修改人")
    private String updater;

    @Schema(description = "修改人名称")
    private String updateName;

    @Schema(description = "修改时间")
    private LocalDateTime updateTime;

    @Schema(description = "码长")
    private BigDecimal yardLength;

    @Schema(description = "马克长(损耗)")
    private BigDecimal markerPropLength;

    @Schema(description = "用码量")
    private BigDecimal useMarker;

    @Schema(description = "工作指令单主键")
    private String instructFormId;

    @Schema(description = "工作指令单床次")
    private Integer instructFormBedNum;

    @Schema(description = "唛架批次主键")
    private String markerBatchId;

    @Schema(description = "唛架批次")
    private String markerBatchName;

    @Schema(description = "唛架床次")
    private Integer markerBedNum;

    @Schema(description = "唛架长度")
    private BigDecimal markerLength;

    @Schema(description = "本次层数")
    private Integer currentStorey;

    @Schema(description = "工作指令单关联顺序号")
    private String sortNumber;

    @Schema(description = "工作指令单裁剪信息设置表主键")
    private String instructFormCropInfoId;

    @Schema(description = "A布顺序号以及对应件数")
    private String sortQuality;

    @Schema(description = "yd码")
    private BigDecimal ydYard;

    @Schema(description = "编号")
    private String code;
}
